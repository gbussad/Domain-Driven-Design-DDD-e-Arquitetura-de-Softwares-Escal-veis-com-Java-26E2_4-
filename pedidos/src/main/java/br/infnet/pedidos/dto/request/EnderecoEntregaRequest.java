package br.infnet.pedidos.dto.request;

public record EnderecoEntregaRequest(
        String logradouro,
        String numero,
        String bairro,
        String cidade,
        String estado,
        String cep
) {
}
