package br.com.fiap.bank.atm.application;

import br.com.fiap.bank.atm.model.entities.Conta;
import br.com.fiap.bank.atm.model.entities.Movimentacao;
import br.com.fiap.bank.atm.model.valueobjects.Dinheiro;

import java.util.List;

public class ContaService {
    private Conta conta;

    public ContaService(Conta conta) {
        this.conta = conta;
    }

    public void realizarDeposito(Dinheiro valor) {
        conta.realizarDeposito(valor);
    }

    public void realizarSaque(Dinheiro valor) {
        conta.realizarSaque(valor);
    }

    public Dinheiro obterSaldo() {
        return conta.getSaldo();
    }

    public List<Movimentacao> obterMovimentacoes() {
        return conta.getMovimentacoes();
    }

    public Conta getConta() {
        return conta;
    }
}
