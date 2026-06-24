package br.infnet.pedidos.service;

import br.infnet.pedidos.domain.model.Pedido;
import br.infnet.pedidos.events.PedidoAprovadoEvent;
import br.infnet.pedidos.events.PedidoProntoParaEnvioEvent;
import java.time.Instant;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoEventoPublisherService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${petfriends.kafka.topics.pedido-aprovado}")
    private String pedidoAprovadoTopic;

    @Value("${petfriends.kafka.topics.pedido-pronto-envio}")
    private String pedidoProntoEnvioTopic;

    public PedidoAprovadoEvent publicarPedidoAprovado(Pedido pedido, String correlationId) {
        PedidoAprovadoEvent event = PedidoAprovadoEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .pedidoId(pedido.getId())
                .clienteId(pedido.getClienteId())
                .correlationId(correlationId)
                .ocorridoEm(Instant.now())
                .itens(pedido.getItens().stream()
                        .map(item -> PedidoAprovadoEvent.ItemPedido.builder()
                                .produtoId(item.getProdutoId())
                                .sku(item.getSku())
                                .nomeProduto(item.getNomeProduto())
                                .quantidade(item.getQuantidade())
                                .build())
                        .toList())
                .build();

        kafkaTemplate.send(pedidoAprovadoTopic, pedido.getId(), event);
        return event;
    }

    public PedidoProntoParaEnvioEvent publicarPedidoProntoParaEnvio(Pedido pedido, String correlationId) {
        PedidoProntoParaEnvioEvent event = PedidoProntoParaEnvioEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .pedidoId(pedido.getId())
                .clienteId(pedido.getClienteId())
                .correlationId(correlationId)
                .ocorridoEm(Instant.now())
                .enderecoEntrega(PedidoProntoParaEnvioEvent.EnderecoEntrega.builder()
                        .logradouro(pedido.getEnderecoEntrega().getLogradouro())
                        .numero(pedido.getEnderecoEntrega().getNumero())
                        .bairro(pedido.getEnderecoEntrega().getBairro())
                        .cidade(pedido.getEnderecoEntrega().getCidade())
                        .estado(pedido.getEnderecoEntrega().getEstado())
                        .cep(pedido.getEnderecoEntrega().getCep())
                        .build())
                .build();

        kafkaTemplate.send(pedidoProntoEnvioTopic, pedido.getId(), event);
        return event;
    }
}
