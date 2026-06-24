package br.infnet.transporte.service;

import br.infnet.transporte.domain.model.EnderecoEntrega;
import br.infnet.transporte.domain.model.Entrega;
import br.infnet.transporte.events.PedidoProntoParaEnvioEvent;
import br.infnet.transporte.repository.EntregaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PedidoEventoService {

    private final EntregaRepository entregaRepository;

    @Transactional
    public Entrega tratarPedidoProntoParaEnvio(PedidoProntoParaEnvioEvent event) {
        log.info("Recebido evento PedidoProntoParaEnvio: pedidoId={}, correlationId={}",
                event.getPedidoId(), event.getCorrelationId());

        return entregaRepository.findByPedidoId(event.getPedidoId())
                .orElseGet(() -> criarEntrega(event));
    }

    private Entrega criarEntrega(PedidoProntoParaEnvioEvent event) {
        PedidoProntoParaEnvioEvent.EnderecoEntregaPayload enderecoEvento = event.getEnderecoEntrega();
        EnderecoEntrega endereco = EnderecoEntrega.of(
                enderecoEvento.getLogradouro(),
                enderecoEvento.getNumero(),
                enderecoEvento.getBairro(),
                enderecoEvento.getCidade(),
                enderecoEvento.getEstado(),
                enderecoEvento.getCep());

        Entrega entrega = Entrega.criar(event.getPedidoId(), event.getClienteId(), endereco);
        Entrega salva = entregaRepository.save(entrega);
        log.info("Entrega criada: pedidoId={}, codigoRastreamento={}",
                salva.getPedidoId(), salva.getCodigoRastreamento());
        return salva;
    }
}
