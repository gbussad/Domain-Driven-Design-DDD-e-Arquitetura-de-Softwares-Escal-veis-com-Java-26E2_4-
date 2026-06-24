package br.infnet.almoxarifado.events;

import java.time.Instant;
import java.util.List;
import lombok.Data;

@Data
public class PedidoAprovadoEvent {

    private String eventId;
    private String pedidoId;
    private String clienteId;
    private String correlationId;
    private Instant ocorridoEm;
    private List<ItemPedido> itens;

    @Data
    public static class ItemPedido {
        private String produtoId;
        private String sku;
        private String nomeProduto;
        private Integer quantidade;
    }
}
