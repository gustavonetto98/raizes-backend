package br.com.raizes.infrastructure.repository;

import br.com.raizes.domain.entity.CanalPedido;
import br.com.raizes.domain.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByCanalPedido(CanalPedido canalPedido);

}