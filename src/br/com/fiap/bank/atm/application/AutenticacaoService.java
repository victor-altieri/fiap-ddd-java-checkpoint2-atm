package br.com.fiap.bank.atm.application;

import br.com.fiap.bank.atm.model.entities.Conta;

public class AutenticacaoService {
    private Conta conta;

    public AutenticacaoService(Conta conta) {
        this.conta = conta;
    }

    public Boolean autorizar(String senha) {
        if (conta.getContaAcesso().isBloqueado()) {
            return Boolean.FALSE;
        }
        return conta.getContaAcesso().validarSenha(senha);
    }

    public Boolean contaBloqueada() {
        return conta.getContaAcesso().isBloqueado();
    }
}
