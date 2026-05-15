package br.com.fiap.bank.atm.model.entities;

import br.com.fiap.bank.atm.model.enumeration.StatusConta;
import br.com.fiap.bank.atm.model.enumeration.TipoMovimentacao;
import br.com.fiap.bank.atm.model.valueobjects.ContaAcesso;
import br.com.fiap.bank.atm.model.valueobjects.Dinheiro;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Conta extends BaseEntity{
    protected Cliente cliente;
    protected Dinheiro saldo;
    protected Double taxa;
    protected StatusConta status;
    protected LocalDate dataAbertura;
    protected ContaAcesso contaAcesso;
    protected List<Movimentacao> movimentacoes;

    protected Conta(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldo, Double taxaMensal) {
        super();
        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.saldo = saldo;
        this.taxa = taxaMensal;
        this.status = StatusConta.ATIVA;
        this.dataAbertura = LocalDate.now();
        this.movimentacoes = new ArrayList<>();
    }

    // Template Method: define o algoritmo do saque
    public void realizarSaque(Dinheiro valor) {
        if (valor == null || !valor.ehPositivo()) {
            throw new IllegalArgumentException("Valor de saque deve ser positivo.");
        }
        if (status != StatusConta.ATIVA) {
            throw new IllegalStateException("Conta não está ativa para operações.");
        }
        sacar(valor);
        registrarMovimentacao(valor, TipoMovimentacao.SAQUE);
        aplicarRegraDeTaxa();
    }
    public void realizarDeposito(Dinheiro valor) {
        if (valor == null || !valor.ehPositivo()) {
            throw new IllegalArgumentException("Valor de depósito deve ser positivo.");
        }
        if (status != StatusConta.ATIVA) {
            throw new IllegalStateException("Conta não está ativa para operações.");
        }
        depositar(valor);
        registrarMovimentacao(valor, TipoMovimentacao.DEPOSITO);
    }

    // Hook method — subclasses definem a taxa específica
    protected abstract void aplicarRegraDeTaxa();

    private void sacar(Dinheiro valor) {
        if (saldo.menorQue(valor)) {
            throw new IllegalStateException("Saldo insuficiente para realizar o saque.");
        }
        saldo = saldo.subtrair(valor);
    }

    private void depositar(Dinheiro valor) {
        saldo = saldo.somar(valor);
    }

    protected void registrarMovimentacao(Dinheiro valor, TipoMovimentacao tipo) {
        movimentacoes.add(new Movimentacao(valor, tipo));
    }

    public Dinheiro getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public StatusConta getStatus() {
        return status;
    }

    public ContaAcesso getContaAcesso() {
        return contaAcesso;
    }

    public List<Movimentacao> getMovimentacoes() {
        return new ArrayList<>(movimentacoes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Conta other = (Conta) obj;
        return getId().equals(other.getId());
    }

}
