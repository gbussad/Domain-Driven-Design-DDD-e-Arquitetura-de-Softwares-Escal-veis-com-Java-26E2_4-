package br.infnet.pedidos.dto.response;

public record ItemPedidoResponse(
        String produtoId,
        String sku,
        String nomeProduto,
        Integer quantidade
) {
}
