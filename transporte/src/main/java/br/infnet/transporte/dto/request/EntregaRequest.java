package br.infnet.transporte.dto.request;

public record EntregaRequest(
        String pedidoId,
        String clienteId,
        EnderecoEntregaRequest enderecoEntrega
) {
}
