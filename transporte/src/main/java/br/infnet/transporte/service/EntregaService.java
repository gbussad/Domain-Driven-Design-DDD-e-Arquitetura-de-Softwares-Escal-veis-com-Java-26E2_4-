package br.infnet.transporte.service;

import br.infnet.transporte.domain.model.Entrega;
import br.infnet.transporte.dto.request.EntregaRequest;
import br.infnet.transporte.dto.response.EntregaResponse;
import br.infnet.transporte.mapper.EntregaMapper;
import br.infnet.transporte.repository.EntregaRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EntregaService {

    private final EntregaRepository entregaRepository;
    private final EntregaMapper entregaMapper;

    @Transactional
    public EntregaResponse criar(EntregaRequest request) {
        Entrega entrega = entregaRepository.save(entregaMapper.toEntity(request));
        return entregaMapper.toResponse(entrega);
    }

    public List<EntregaResponse> listar() {
        return entregaMapper.toResponseList(entregaRepository.findAll());
    }

    public EntregaResponse buscar(Long id) {
        return entregaMapper.toResponse(buscarEntrega(id));
    }

    public EntregaResponse buscarPorPedido(String pedidoId) {
        return entregaMapper.toResponse(entregaRepository.findByPedidoId(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Entrega nao encontrada para o pedido: " + pedidoId)));
    }

    @Transactional
    public EntregaResponse iniciarTransporte(Long id) {
        Entrega entrega = buscarEntrega(id);
        entrega.iniciarTransporte();
        return entregaMapper.toResponse(entregaRepository.save(entrega));
    }

    @Transactional
    public EntregaResponse entregar(Long id) {
        Entrega entrega = buscarEntrega(id);
        entrega.entregar();
        return entregaMapper.toResponse(entregaRepository.save(entrega));
    }

    @Transactional
    public EntregaResponse devolver(Long id) {
        Entrega entrega = buscarEntrega(id);
        entrega.devolver();
        return entregaMapper.toResponse(entregaRepository.save(entrega));
    }

    @Transactional
    public EntregaResponse extraviar(Long id) {
        Entrega entrega = buscarEntrega(id);
        entrega.extraviar();
        return entregaMapper.toResponse(entregaRepository.save(entrega));
    }

    private Entrega buscarEntrega(Long id) {
        return entregaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Entrega nao encontrada: " + id));
    }
}
