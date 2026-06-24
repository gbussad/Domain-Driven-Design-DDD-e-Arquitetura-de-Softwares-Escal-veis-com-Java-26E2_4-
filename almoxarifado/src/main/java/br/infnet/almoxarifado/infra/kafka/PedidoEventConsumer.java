package br.infnet.almoxarifado.infra.kafka;

import br.infnet.almoxarifado.events.PedidoAprovadoEvent;
import br.infnet.almoxarifado.service.PedidoEventoService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PedidoEventConsumer {

    private final PedidoEventoService pedidoEventoService;

    @KafkaListener(topics = "${petfriends.kafka.topics.pedido-aprovado}", groupId = "petfriends-almoxarifado")
    public void receberPedidoAprovado(PedidoAprovadoEvent event) {
        pedidoEventoService.tratarPedidoAprovado(event);
    }
}
