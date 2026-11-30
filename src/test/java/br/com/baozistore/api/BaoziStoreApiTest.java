package br.com.baozistore.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BaoziStoreApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void deveCriarConsultarListarEExcluirClienteProdutoEPedido() throws Exception {
        MvcResult clienteResult = mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"EltonSilva5403139\",\"clienteDesde\":\"2026-11-30\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("EltonSilva5403139"))
                .andReturn();
        long clienteId = idFrom(clienteResult);

        MvcResult produtoResult = mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Baozi Tradicional\",\"preco\":8.50,\"estoque\":true}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Baozi Tradicional"))
                .andReturn();
        long produtoId = idFrom(produtoResult);

        MvcResult pedidoResult = mockMvc.perform(post("/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":" + clienteId
                                + ",\"produtoId\":" + produtoId + ",\"quantidade\":4}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.clienteId").value(clienteId))
                .andExpect(jsonPath("$.produtoId").value(produtoId))
                .andExpect(jsonPath("$.quantidade").value(4))
                .andReturn();
        long pedidoId = idFrom(pedidoResult);

        mockMvc.perform(get("/clientes")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(clienteId));
        mockMvc.perform(get("/clientes/{id}", clienteId)).andExpect(status().isOk());
        mockMvc.perform(get("/produtos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(produtoId));
        mockMvc.perform(get("/produtos/{id}", produtoId)).andExpect(status().isOk());
        mockMvc.perform(get("/pedidos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(pedidoId));
        mockMvc.perform(get("/pedidos/{id}", pedidoId)).andExpect(status().isOk());

        mockMvc.perform(delete("/pedidos/{id}", pedidoId)).andExpect(status().isNoContent());
        mockMvc.perform(delete("/produtos/{id}", produtoId)).andExpect(status().isNoContent());
        mockMvc.perform(delete("/clientes/{id}", clienteId)).andExpect(status().isNoContent());
    }

    @Test
    void deveRejeitarPedidoComClienteInexistente() throws Exception {
        mockMvc.perform(post("/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":9999,\"produtoId\":9999,\"quantidade\":1}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deveExibirStatusERecursosNaRaiz() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("online"))
                .andExpect(jsonPath("$.recursos.clientes").value("/clientes"));
    }

    private long idFrom(MvcResult result) throws Exception {
        JsonNode response = objectMapper.readTree(result.getResponse().getContentAsString());
        return response.get("id").asLong();
    }
}
