package br.infnet.pedidos.events;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoProntoParaEnvioEvent {

    private String eventId;
    private String pedidoId;
    private String clienteId;
    private String correlationId;
    private Instant ocorridoEm;
    private EnderecoEntrega enderecoEntrega;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EnderecoEntrega {
        private String logradouro;
        private String numero;
        private String bairro;
        private String cidade;
        private String estado;
        private String cep;
    }
}
