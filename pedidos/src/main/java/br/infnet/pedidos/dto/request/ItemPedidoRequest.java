package br.infnet.pedidos.dto.request;

public record ItemPedidoRequest(
        String produtoId,
        String sku,
        String nomeProduto,
        Integer quantidade
) {
}
