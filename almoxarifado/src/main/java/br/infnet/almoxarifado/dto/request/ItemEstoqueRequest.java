package br.infnet.almoxarifado.dto.request;

public record ItemEstoqueRequest(
        String produtoId,
        String sku,
        String nomeProduto,
        String descricao,
        Integer quantidadeDisponivel
) {
}
