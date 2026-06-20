package br.com.raizes.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pedidoId;

    private Double valor;

    @Enumerated(EnumType.STRING)
    private StatusPagamento status;

    private String mensagemRetorno;

    private LocalDateTime criadoEm;

    public Pagamento() {
    }

    public Pagamento(Long pedidoId, Double valor, StatusPagamento status, String mensagemRetorno) {
        this.pedidoId = pedidoId;
        this.valor = valor;
        this.status = status;
        this.mensagemRetorno = mensagemRetorno;
        this.criadoEm = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public Double getValor() {
        return valor;
    }

    public StatusPagamento getStatus() {
        return status;
    }

    public String getMensagemRetorno() {
        return mensagemRetorno;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }
}