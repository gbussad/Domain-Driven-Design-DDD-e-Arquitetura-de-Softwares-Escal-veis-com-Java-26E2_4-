package br.infnet.pedidos.domain.model;

import br.infnet.pedidos.enums.StatusPedido;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "pedido")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Pedido {

    @Id
    private String id;

    @Column(nullable = false)
    private String clienteId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusPedido status;

    @Embedded
    private EnderecoEntrega enderecoEntrega;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "pedido_item", joinColumns = @JoinColumn(name = "pedido_id"))
    private List<ItemPedido> itens = new ArrayList<>();

    @Column(nullable = false)
    private Instant criadoEm;

    @Column(nullable = false)
    private Instant atualizadoEm;

    public Pedido(String id, String clienteId, EnderecoEntrega enderecoEntrega, List<ItemPedido> itens) {
        this.id = id;
        this.clienteId = clienteId;
        this.enderecoEntrega = enderecoEntrega;
        this.itens = new ArrayList<>(itens);
        this.status = StatusPedido.NOVO;
        this.criadoEm = Instant.now();
        this.atualizadoEm = this.criadoEm;
    }

    public void aprovar() {
        this.status = StatusPedido.EM_PREPARACAO;
        this.atualizadoEm = Instant.now();
    }

    public void marcarProntoParaEnvio() {
        this.status = StatusPedido.PRONTO_PARA_ENVIO;
        this.atualizadoEm = Instant.now();
    }

    public void cancelar() {
        this.status = StatusPedido.CANCELADO;
        this.atualizadoEm = Instant.now();
    }
}
