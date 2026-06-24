package br.infnet.pedidos.dto.request;

import java.util.List;

public record PedidoRequest(
        String id,
        String clienteId,
        EnderecoEntregaRequest enderecoEntrega,
        List<ItemPedidoRequest> itens
) {
}
