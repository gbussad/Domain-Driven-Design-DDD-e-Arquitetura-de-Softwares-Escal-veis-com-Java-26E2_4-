package br.infnet.almoxarifado.dto.response;

public record ItemEstoqueResponse(
        Long id,
        String produtoId,
        String sku,
        String descricao,
        QuantidadeResponse quantidade
) {
}
