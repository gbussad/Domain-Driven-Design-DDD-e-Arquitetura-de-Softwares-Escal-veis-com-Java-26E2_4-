package br.infnet.almoxarifado.mapper;

import br.infnet.almoxarifado.domain.model.ItemEstoque;
import br.infnet.almoxarifado.domain.model.Quantidade;
import br.infnet.almoxarifado.dto.request.ItemEstoqueRequest;
import br.infnet.almoxarifado.dto.response.ItemEstoqueResponse;
import br.infnet.almoxarifado.dto.response.QuantidadeResponse;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class ItemEstoqueMapper {

    public ItemEstoque toEntity(ItemEstoqueRequest request) {
        return new ItemEstoque(
                request.produtoId(),
                request.sku(),
                descricao(request),
                Quantidade.inicial(request.quantidadeDisponivel()));
    }

    public ItemEstoqueResponse toResponse(ItemEstoque itemEstoque) {
        return new ItemEstoqueResponse(
                itemEstoque.getId(),
                itemEstoque.getProdutoId(),
                itemEstoque.getSku(),
                itemEstoque.getDescricao(),
                new QuantidadeResponse(
                        itemEstoque.getQuantidade().getDisponivel(),
                        itemEstoque.getQuantidade().getReservada()));
    }

    public List<ItemEstoqueResponse> toResponseList(List<ItemEstoque> itens) {
        return itens.stream().map(this::toResponse).toList();
    }

    private String descricao(ItemEstoqueRequest request) {
        if (request.descricao() != null && !request.descricao().isBlank()) {
            return request.descricao();
        }
        return request.nomeProduto();
    }
}
