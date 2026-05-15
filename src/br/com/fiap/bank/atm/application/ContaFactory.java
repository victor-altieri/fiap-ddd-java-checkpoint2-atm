package br.com.fiap.bank.atm.application;

import br.com.fiap.bank.atm.model.entities.Cliente;
import br.com.fiap.bank.atm.model.entities.Conta;
import br.com.fiap.bank.atm.model.entities.ContaCorrente;
import br.com.fiap.bank.atm.model.entities.ContaPoupanca;
import br.com.fiap.bank.atm.model.valueobjects.ContaAcesso;
import br.com.fiap.bank.atm.model.valueobjects.Dinheiro;

public class ContaFactory {

    private static ContaFactory instance;

    private ContaFactory() {}

    public static ContaFactory getInstance() {
        if (instance == null) {
            instance = new ContaFactory();
        }
        return instance;
    }

    public Conta criarContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldo) {
        return new ContaCorrente(cliente, contaAcesso, saldo);
    }

    public Conta criarContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldo) {
        return new ContaPoupanca(cliente, contaAcesso, saldo);
    }
}
