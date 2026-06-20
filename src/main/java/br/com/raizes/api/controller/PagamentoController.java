package br.com.raizes.api.controller;

import br.com.raizes.domain.entity.Pagamento;
import br.com.raizes.domain.entity.Pedido;
import br.com.raizes.domain.entity.StatusPagamento;
import br.com.raizes.infrastructure.repository.PagamentoRepository;
import br.com.raizes.infrastructure.repository.PedidoRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    private final PagamentoRepository pagamentoRepository;
    private final PedidoRepository pedidoRepository;

    public PagamentoController(PagamentoRepository pagamentoRepository, PedidoRepository pedidoRepository) {
        this.pagamentoRepository = pagamentoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @PostMapping("/mock")
    public Pagamento pagarMock(@RequestParam Long pedidoId,
                               @RequestParam Boolean aprovado) {

        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado."));

        StatusPagamento statusPagamento;
        String mensagem;

        if (aprovado) {
            pedido.marcarComoPago();
            statusPagamento = StatusPagamento.APROVADO;
            mensagem = "Pagamento mock aprovado.";
        } else {
            pedido.cancelar();
            statusPagamento = StatusPagamento.RECUSADO;
            mensagem = "Pagamento mock recusado.";
        }

        pedidoRepository.save(pedido);

        Pagamento pagamento = new Pagamento(
                pedido.getId(),
                pedido.getValorTotal(),
                statusPagamento,
                mensagem
        );

        return pagamentoRepository.save(pagamento);
    }
}