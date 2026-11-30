package br.com.baozistore.api.controller;

import br.com.baozistore.api.model.Pedido;

public class PedidoResponse {

    private Long id;
    private Long clienteId;
    private Long produtoId;
    private Integer quantidade;

    public PedidoResponse(Pedido pedido) {
        this.id = pedido.getId();
        this.clienteId = pedido.getCliente().getId();
        this.produtoId = pedido.getProduto().getId();
        this.quantidade = pedido.getQuantidade();
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }
}
