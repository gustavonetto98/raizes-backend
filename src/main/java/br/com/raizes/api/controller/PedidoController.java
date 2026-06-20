package br.com.raizes.api.controller;

import br.com.raizes.domain.entity.CanalPedido;
import br.com.raizes.domain.entity.Pedido;
import br.com.raizes.infrastructure.repository.PedidoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;

    public PedidoController(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @PostMapping
    public Pedido criarPedido(@RequestParam Long clienteId,
                              @RequestParam CanalPedido canalPedido) {

        Pedido pedido = new Pedido(clienteId, canalPedido);

        return pedidoRepository.save(pedido);
    }

    @GetMapping
    public List<Pedido> listarPedidos(
            @RequestParam(required = false) CanalPedido canalPedido) {

        if (canalPedido != null) {
            return pedidoRepository.findByCanalPedido(canalPedido);
        }

        return pedidoRepository.findAll();
    }
}