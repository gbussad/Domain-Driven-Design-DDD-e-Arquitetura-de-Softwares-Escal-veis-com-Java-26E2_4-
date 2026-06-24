package br.infnet.transporte.repository;

import br.infnet.transporte.domain.model.Entrega;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntregaRepository extends JpaRepository<Entrega, Long> {

    Optional<Entrega> findByPedidoId(String pedidoId);
}
