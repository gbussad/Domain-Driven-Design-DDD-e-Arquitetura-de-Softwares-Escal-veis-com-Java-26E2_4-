package br.infnet.pedidos.dto.response;

import br.infnet.pedidos.enums.StatusPedido;
import java.time.Instant;
import java.util.List;

public record PedidoResponse(
        String id,
        String clienteId,
        StatusPedido status,
        EnderecoEntregaResponse enderecoEntrega,
        List<ItemPedidoResponse> itens,
        Instant criadoEm,
        Instant atualizadoEm
) {
}
