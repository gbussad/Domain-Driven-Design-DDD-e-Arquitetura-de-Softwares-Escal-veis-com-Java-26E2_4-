package br.infnet.almoxarifado.service;

import br.infnet.almoxarifado.domain.model.ItemEstoque;
import br.infnet.almoxarifado.events.PedidoAprovadoEvent;
import br.infnet.almoxarifado.repository.ItemEstoqueRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PedidoEventoService {

    private final ItemEstoqueRepository itemEstoqueRepository;

    @Transactional
    public void tratarPedidoAprovado(PedidoAprovadoEvent event) {
        log.info("Recebido evento PedidoAprovado: pedidoId={}, correlationId={}",
                event.getPedidoId(), event.getCorrelationId());

        event.getItens().forEach(item -> {
            ItemEstoque itemEstoque = itemEstoqueRepository.findByProdutoId(item.getProdutoId())
                    .orElseThrow(() -> new IllegalStateException(
                            "Produto nao cadastrado no almoxarifado: " + item.getProdutoId()));

            itemEstoque.reservar(item.getQuantidade());
            itemEstoqueRepository.save(itemEstoque);
            log.info("Reserva realizada: produtoId={}, quantidade={}, pedidoId={}",
                    item.getProdutoId(), item.getQuantidade(), event.getPedidoId());
        });
    }
}
