package br.com.raizes.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clienteId;

    @Enumerated(EnumType.STRING)
    private CanalPedido canalPedido;

    @Enumerated(EnumType.STRING)
    private StatusPedido status;

    private Double valorTotal;

    private LocalDateTime criadoEm;

    public Pedido() {
    }

    public Pedido(Long clienteId, CanalPedido canalPedido) {
        this.clienteId = clienteId;
        this.canalPedido = canalPedido;
        this.status = StatusPedido.AGUARDANDO_PAGAMENTO;
        this.valorTotal = 0.0;
        this.criadoEm = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public CanalPedido getCanalPedido() {
        return canalPedido;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void definirValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void marcarComoPago() {
        this.status = StatusPedido.PAGO;
    }

    public void cancelar() {
        this.status = StatusPedido.CANCELADO;
    }
}