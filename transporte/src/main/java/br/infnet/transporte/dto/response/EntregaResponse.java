package br.infnet.transporte.dto.response;

import br.infnet.transporte.enums.StatusEntrega;
import java.time.Instant;

public record EntregaResponse(
        Long id,
        String pedidoId,
        String clienteId,
        String codigoRastreamento,
        EnderecoEntregaResponse enderecoEntrega,
        StatusEntrega status,
        Instant criadaEm,
        Instant atualizadaEm
) {
}
