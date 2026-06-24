package br.infnet.pedidos.events;

import java.time.Instant;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoAprovadoEvent {

    private String eventId;
    private String pedidoId;
    private String clienteId;
    private String correlationId;
    private Instant ocorridoEm;
    private List<ItemPedido> itens;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ItemPedido {
        private String produtoId;
        private String sku;
        private String nomeProduto;
        private Integer quantidade;
    }
}
