package br.infnet.almoxarifado.repository;

import br.infnet.almoxarifado.domain.model.ItemEstoque;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemEstoqueRepository extends JpaRepository<ItemEstoque, Long> {

    Optional<ItemEstoque> findByProdutoId(String produtoId);
}
