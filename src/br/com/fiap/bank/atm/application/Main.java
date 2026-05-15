package br.com.fiap.bank.atm.application;

import br.com.fiap.bank.atm.infrastructure.ContaRepository;
import br.com.fiap.bank.atm.model.entities.Cliente;
import br.com.fiap.bank.atm.model.entities.Conta;
import br.com.fiap.bank.atm.model.valueobjects.ContaAcesso;
import br.com.fiap.bank.atm.model.valueobjects.Dinheiro;
import br.com.fiap.bank.atm.presentation.TerminalBancarioController;

public class Main {
    public static void main(String[] args){
        // Infraestrutura
        ContaRepository repositorio = new ContaRepository();

        // Factory (Singleton)
        ContaFactory factory = ContaFactory.getInstance();

        // Dados do cliente e conta (simulação em memória)
        Cliente cliente = new Cliente("Victor");
        ContaAcesso acesso = new ContaAcesso("1234");
        Dinheiro saldoInicial = new Dinheiro("1000.00");

        // Criação polimórfica via Factory — altere para criarContaPoupanca para testar
        Conta conta = factory.criarContaCorrente(cliente, acesso, saldoInicial);

        // Persiste no repositório em memória
        repositorio.salvar(conta);

        // Camada de aplicação
        ContaService contaService = new ContaService(conta);
        AutenticacaoService autorizacaoService = new AutenticacaoService(conta);

        // Camada de apresentação inicia o fluxo
        TerminalBancarioController terminal =
                new TerminalBancarioController(contaService, autorizacaoService);

        terminal.iniciar();
    }
}
