package br.infnet.transporte.mapper;

import br.infnet.transporte.domain.model.EnderecoEntrega;
import br.infnet.transporte.domain.model.Entrega;
import br.infnet.transporte.dto.request.EnderecoEntregaRequest;
import br.infnet.transporte.dto.request.EntregaRequest;
import br.infnet.transporte.dto.response.EnderecoEntregaResponse;
import br.infnet.transporte.dto.response.EntregaResponse;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class EntregaMapper {

    public Entrega toEntity(EntregaRequest request) {
        return Entrega.criar(
                request.pedidoId(),
                request.clienteId(),
                toEndereco(request.enderecoEntrega()));
    }

    public EntregaResponse toResponse(Entrega entrega) {
        return new EntregaResponse(
                entrega.getId(),
                entrega.getPedidoId(),
                entrega.getClienteId(),
                entrega.getCodigoRastreamento(),
                toEnderecoResponse(entrega.getEnderecoEntrega()),
                entrega.getStatus(),
                entrega.getCriadaEm(),
                entrega.getAtualizadaEm());
    }

    public List<EntregaResponse> toResponseList(List<Entrega> entregas) {
        return entregas.stream().map(this::toResponse).toList();
    }

    private EnderecoEntrega toEndereco(EnderecoEntregaRequest request) {
        return EnderecoEntrega.of(
                request.logradouro(),
                request.numero(),
                request.bairro(),
                request.cidade(),
                request.estado(),
                request.cep());
    }

    private EnderecoEntregaResponse toEnderecoResponse(EnderecoEntrega endereco) {
        return new EnderecoEntregaResponse(
                endereco.getLogradouro(),
                endereco.getNumero(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getEstado(),
                endereco.getCep());
    }
}
