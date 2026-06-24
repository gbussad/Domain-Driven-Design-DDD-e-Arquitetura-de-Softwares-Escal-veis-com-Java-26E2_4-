package br.infnet.transporte.infra.kafka;

import br.infnet.transporte.events.PedidoProntoParaEnvioEvent;
import br.infnet.transporte.service.PedidoEventoService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PedidoEventConsumer {

    private final PedidoEventoService pedidoEventoService;

    @KafkaListener(topics = "${petfriends.kafka.topics.pedido-pronto-envio}", groupId = "petfriends-transporte")
    public void receberPedidoProntoParaEnvio(PedidoProntoParaEnvioEvent event) {
        pedidoEventoService.tratarPedidoProntoParaEnvio(event);
    }
}
