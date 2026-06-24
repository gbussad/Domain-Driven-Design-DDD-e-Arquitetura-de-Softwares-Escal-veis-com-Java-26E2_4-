package br.infnet.pedidos.service;

import br.infnet.pedidos.domain.model.Pedido;
import br.infnet.pedidos.dto.request.PedidoRequest;
import br.infnet.pedidos.dto.response.PedidoResponse;
import br.infnet.pedidos.events.PedidoAprovadoEvent;
import br.infnet.pedidos.events.PedidoProntoParaEnvioEvent;
import br.infnet.pedidos.mapper.PedidoMapper;
import br.infnet.pedidos.repository.PedidoRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;
    private final PedidoEventoPublisherService pedidoEventoPublisherService;

    @Transactional
    public PedidoResponse criar(PedidoRequest request) {
        Pedido pedido = pedidoRepository.save(pedidoMapper.toEntity(request));
        return pedidoMapper.toResponse(pedido);
    }

    public List<PedidoResponse> listar() {
        return pedidoMapper.toResponseList(pedidoRepository.findAll());
    }

    public PedidoResponse buscar(String id) {
        return pedidoMapper.toResponse(buscarPedido(id));
    }

    @Transactional
    public PedidoAprovadoEvent aprovar(String id, String correlationId) {
        Pedido pedido = buscarPedido(id);
        pedido.aprovar();
        pedidoRepository.save(pedido);
        return pedidoEventoPublisherService.publicarPedidoAprovado(pedido, correlationId);
    }

    @Transactional
    public PedidoProntoParaEnvioEvent marcarProntoParaEnvio(String id, String correlationId) {
        Pedido pedido = buscarPedido(id);
        pedido.marcarProntoParaEnvio();
        pedidoRepository.save(pedido);
        return pedidoEventoPublisherService.publicarPedidoProntoParaEnvio(pedido, correlationId);
    }

    @Transactional
    public PedidoResponse cancelar(String id) {
        Pedido pedido = buscarPedido(id);
        pedido.cancelar();
        return pedidoMapper.toResponse(pedidoRepository.save(pedido));
    }

    private Pedido buscarPedido(String id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido nao encontrado: " + id));
    }
}
