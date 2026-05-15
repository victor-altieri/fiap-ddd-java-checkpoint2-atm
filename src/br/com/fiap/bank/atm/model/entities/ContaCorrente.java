package br.com.fiap.bank.atm.model.entities;

import br.com.fiap.bank.atm.model.enumeration.TipoMovimentacao;
import br.com.fiap.bank.atm.model.valueobjects.ContaAcesso;
import br.com.fiap.bank.atm.model.valueobjects.Dinheiro;

public class ContaCorrente extends Conta{
    private static final Double TAXA_MANUTENCAO = -25.00;

    public ContaCorrente(Cliente cliente, Dinheiro saldo){
        super(cliente, new ContaAcesso("1234"), saldo, TAXA_MANUTENCAO);
    }

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldo) {
        super(cliente, contaAcesso, saldo, TAXA_MANUTENCAO);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        Dinheiro taxaSaque = new Dinheiro(String.valueOf(Math.abs(TAXA_MANUTENCAO)));
        if (saldo.maiorOuIgualQue(taxaSaque)) {
            saldo = saldo.subtrair(taxaSaque);
            registrarMovimentacao(taxaSaque, TipoMovimentacao.TAXA);
        }
    }

    public void aplicarTaxaMensal() {
        aplicarRegraDeTaxa();
    }
}

