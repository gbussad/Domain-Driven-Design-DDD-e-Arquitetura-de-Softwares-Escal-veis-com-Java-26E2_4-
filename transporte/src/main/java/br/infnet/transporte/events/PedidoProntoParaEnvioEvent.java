package br.infnet.transporte.events;

import java.time.Instant;
import lombok.Data;

@Data
public class PedidoProntoParaEnvioEvent {

    private String eventId;
    private String pedidoId;
    private String clienteId;
    private String correlationId;
    private Instant ocorridoEm;
    private EnderecoEntregaPayload enderecoEntrega;

    @Data
    public static class EnderecoEntregaPayload {
        private String logradouro;
        private String numero;
        private String bairro;
        private String cidade;
        private String estado;
        private String cep;
    }
}
