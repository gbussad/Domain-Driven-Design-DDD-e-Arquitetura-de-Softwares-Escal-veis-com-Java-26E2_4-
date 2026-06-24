package br.infnet.pedidos.mapper;

import br.infnet.pedidos.domain.model.EnderecoEntrega;
import br.infnet.pedidos.domain.model.ItemPedido;
import br.infnet.pedidos.domain.model.Pedido;
import br.infnet.pedidos.dto.request.EnderecoEntregaRequest;
import br.infnet.pedidos.dto.request.ItemPedidoRequest;
import br.infnet.pedidos.dto.request.PedidoRequest;
import br.infnet.pedidos.dto.response.EnderecoEntregaResponse;
import br.infnet.pedidos.dto.response.ItemPedidoResponse;
import br.infnet.pedidos.dto.response.PedidoResponse;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public Pedido toEntity(PedidoRequest request) {
        String pedidoId = request.id() == null || request.id().isBlank()
                ? UUID.randomUUID().toString()
                : request.id();

        return new Pedido(
                pedidoId,
                request.clienteId(),
                toEndereco(request.enderecoEntrega()),
                request.itens().stream().map(this::toItem).toList());
    }

    public PedidoResponse toResponse(Pedido pedido) {
        return new PedidoResponse(
                pedido.getId(),
                pedido.getClienteId(),
                pedido.getStatus(),
                toEnderecoResponse(pedido.getEnderecoEntrega()),
                pedido.getItens().stream().map(this::toItemResponse).toList(),
                pedido.getCriadoEm(),
                pedido.getAtualizadoEm());
    }

    public List<PedidoResponse> toResponseList(List<Pedido> pedidos) {
        return pedidos.stream().map(this::toResponse).toList();
    }

    private EnderecoEntrega toEndereco(EnderecoEntregaRequest request) {
        return EnderecoEntrega.of(
                request.logradouro(),
                request.numero(),
                request.bairro(),
                request.cidade(),
                request.estado(),
                request.cep());
    }

    private ItemPedido toItem(ItemPedidoRequest request) {
        return ItemPedido.of(
                request.produtoId(),
                request.sku(),
                request.nomeProduto(),
                request.quantidade());
    }

    private EnderecoEntregaResponse toEnderecoResponse(EnderecoEntrega endereco) {
        return new EnderecoEntregaResponse(
                endereco.getLogradouro(),
                endereco.getNumero(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getEstado(),
                endereco.getCep());
    }

    private ItemPedidoResponse toItemResponse(ItemPedido item) {
        return new ItemPedidoResponse(
                item.getProdutoId(),
                item.getSku(),
                item.getNomeProduto(),
                item.getQuantidade());
    }
}
