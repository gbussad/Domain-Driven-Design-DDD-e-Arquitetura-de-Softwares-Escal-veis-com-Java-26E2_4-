package br.infnet.almoxarifado.domain.model;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "item_estoque", uniqueConstraints = @UniqueConstraint(columnNames = "produto_id"))
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ItemEstoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "produto_id", nullable = false)
    private String produtoId;

    @Column(nullable = false)
    private String sku;

    @Column(nullable = false)
    private String descricao;

    @Embedded
    private Quantidade quantidade;

    public ItemEstoque(String produtoId, String sku, String descricao, Quantidade quantidade) {
        this.produtoId = produtoId;
        this.sku = sku;
        this.descricao = descricao;
        this.quantidade = quantidade;
    }

    public void reservar(Integer quantidadeSolicitada) {
        this.quantidade = this.quantidade.reservar(quantidadeSolicitada);
    }

    public void repor(Integer quantidadeRecebida) {
        this.quantidade = this.quantidade.repor(quantidadeRecebida);
    }
}
