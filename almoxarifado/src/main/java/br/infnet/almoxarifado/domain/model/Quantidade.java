package br.infnet.almoxarifado.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Embeddable
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Quantidade {

    @Column(name = "quantidade_disponivel", nullable = false)
    private Integer disponivel;

    @Column(name = "quantidade_reservada", nullable = false)
    private Integer reservada;

    private Quantidade(Integer disponivel, Integer reservada) {
        if (disponivel == null || disponivel < 0) {
            throw new IllegalArgumentException("Quantidade disponivel nao pode ser negativa.");
        }
        if (reservada == null || reservada < 0) {
            throw new IllegalArgumentException("Quantidade reservada nao pode ser negativa.");
        }
        this.disponivel = disponivel;
        this.reservada = reservada;
    }

    public static Quantidade inicial(Integer disponivel) {
        return new Quantidade(disponivel, 0);
    }

    public Quantidade reservar(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade reservada deve ser maior que zero.");
        }
        if (disponivel < quantidade) {
            throw new IllegalStateException("Estoque insuficiente para reserva.");
        }
        return new Quantidade(disponivel - quantidade, reservada + quantidade);
    }

    public Quantidade repor(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade para reposicao deve ser maior que zero.");
        }
        return new Quantidade(disponivel + quantidade, reservada);
    }
}
