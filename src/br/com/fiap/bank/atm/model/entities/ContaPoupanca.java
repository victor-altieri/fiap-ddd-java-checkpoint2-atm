package br.com.fiap.bank.atm.model.entities;

import br.com.fiap.bank.atm.model.enumeration.TipoMovimentacao;
import br.com.fiap.bank.atm.model.valueobjects.ContaAcesso;
import br.com.fiap.bank.atm.model.valueobjects.Dinheiro;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ContaPoupanca extends Conta {

    private static final Double RENDIMENTO_MENSAL = 1.1;

    public ContaPoupanca(Cliente cliente, Dinheiro saldo) {
        super(cliente, new ContaAcesso("1234"), saldo, RENDIMENTO_MENSAL);
    }

    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldo) {
        super(cliente, contaAcesso, saldo, RENDIMENTO_MENSAL);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        // Conta poupança não cobra taxa no saque
    }

    public void aplicarRendimentoMensal() {
        BigDecimal fator = BigDecimal.valueOf(RENDIMENTO_MENSAL / 100.0);
        Dinheiro rendimento = new Dinheiro(saldo.getValor().multiply(fator).setScale(2, RoundingMode.HALF_UP));
        saldo = saldo.somar(rendimento);
        registrarMovimentacao(rendimento, TipoMovimentacao.RENDIMENTO);
    }

    public void aplicarTaxaMensal() {
        aplicarRendimentoMensal();
    }
}
