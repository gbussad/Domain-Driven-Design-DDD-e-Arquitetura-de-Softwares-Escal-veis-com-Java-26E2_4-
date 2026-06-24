package br.infnet.transporte.domain.model;

import br.infnet.transporte.enums.StatusEntrega;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "entrega")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pedido_id", nullable = false, unique = true)
    private String pedidoId;

    @Column(name = "cliente_id", nullable = false)
    private String clienteId;

    @Column(name = "codigo_rastreamento", nullable = false, unique = true)
    private String codigoRastreamento;

    @Embedded
    private EnderecoEntrega enderecoEntrega;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEntrega status;

    @Column(name = "criada_em", nullable = false)
    private Instant criadaEm;

    @Column(name = "atualizada_em", nullable = false)
    private Instant atualizadaEm;

    public static Entrega criar(String pedidoId, String clienteId, EnderecoEntrega enderecoEntrega) {
        Entrega entrega = new Entrega();
        entrega.pedidoId = pedidoId;
        entrega.clienteId = clienteId;
        entrega.enderecoEntrega = enderecoEntrega;
        entrega.codigoRastreamento = "PF-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        entrega.status = StatusEntrega.CRIADA;
        entrega.criadaEm = Instant.now();
        entrega.atualizadaEm = entrega.criadaEm;
        return entrega;
    }

    public void iniciarTransporte() {
        this.status = StatusEntrega.EM_TRANSITO;
        this.atualizadaEm = Instant.now();
    }

    public void entregar() {
        this.status = StatusEntrega.ENTREGUE;
        this.atualizadaEm = Instant.now();
    }

    public void devolver() {
        this.status = StatusEntrega.DEVOLVIDA;
        this.atualizadaEm = Instant.now();
    }

    public void extraviar() {
        this.status = StatusEntrega.EXTRAVIADA;
        this.atualizadaEm = Instant.now();
    }
}
