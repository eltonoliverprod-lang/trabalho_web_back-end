package br.com.baozistore.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> inicio() {
        Map<String, String> recursos = new LinkedHashMap<>();
        recursos.put("clientes", "/clientes");
        recursos.put("produtos", "/produtos");
        recursos.put("pedidos", "/pedidos");

        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("api", "Baozi Store API");
        resposta.put("status", "online");
        resposta.put("recursos", recursos);
        resposta.put("operacoes", Arrays.asList("POST", "GET", "GET /{id}", "DELETE /{id}"));
        return resposta;
    }
}
