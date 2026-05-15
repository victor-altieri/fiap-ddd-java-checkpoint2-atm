package br.com.fiap.bank.atm.presentation;

import br.com.fiap.bank.atm.application.AutenticacaoService;
import br.com.fiap.bank.atm.application.ContaService;
import br.com.fiap.bank.atm.model.entities.Movimentacao;
import br.com.fiap.bank.atm.model.valueobjects.Dinheiro;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class TerminalBancarioController {
    private ContaService contaService;
    private AutenticacaoService autorizacaoService;
    private Scanner scanner;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public TerminalBancarioController(ContaService contaService, AutenticacaoService autorizacaoService) {
        this.contaService = contaService;
        this.autorizacaoService = autorizacaoService;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        exibirBoasVindas();

        if (!realizarAutenticacao()) {
            System.out.println("\n  Acesso encerrado. Até mais!");
            return;
        }

        String nomeCliente = contaService.getConta().getCliente().obterPrimeiroNome();
        System.out.println("\n  Bem-vindo(a), " + nomeCliente + "!");

        exibirMenuPrincipal();
    }

    private void exibirBoasVindas() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       FIAP BANK - CAIXA ELETRÔNICO  ║");
        System.out.println("║            Terminal Beta             ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    private Boolean realizarAutenticacao() {
        System.out.println("\n  Por favor, insira sua senha para continuar.");

        while (!autorizacaoService.contaBloqueada()) {
            System.out.print("  Senha: ");
            String senha = scanner.nextLine().trim();

            if (autorizacaoService.autorizar(senha)) {
                return Boolean.TRUE;
            }

            if (autorizacaoService.contaBloqueada()) {
                System.out.println("\n  ⚠ Conta bloqueada por excesso de tentativas!");
                return Boolean.FALSE;
            }

            System.out.println("  Senha incorreta. Tente novamente.");
        }

        return Boolean.FALSE;
    }

    public void exibirMenuPrincipal() {
        Integer opcao = 0;

        do {
            System.out.println("\n┌──────────────────────────────────────┐");
            System.out.println("│           MENU PRINCIPAL             │");
            System.out.println("├──────────────────────────────────────┤");
            System.out.println("│  [ 1 ] Consultar Saldo               │");
            System.out.println("│  [ 2 ] Fazer Depósito                │");
            System.out.println("│  [ 3 ] Fazer Saque                   │");
            System.out.println("│  [ 4 ] Histórico de Movimentações    │");
            System.out.println("│  [ 5 ] Sair                          │");
            System.out.println("└──────────────────────────────────────┘");
            System.out.print("  Opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Opção inválida. Tente novamente.");
                continue;
            }

            switch (opcao) {
                case 1 -> exibirSaldo();
                case 2 -> realizarDeposito();
                case 3 -> realizarSaque();
                case 4 -> exibirMovimentacoes();
                case 5 -> System.out.println("\n  Obrigado por usar o FIAP Bank. Até logo!");
                default -> System.out.println("  Opção inválida. Tente novamente.");
            }

        } while (!opcao.equals(5));
    }

    public void exibirSaldo() {
        System.out.println("\n  ─────────────────────────────────────");
        System.out.println("  Saldo disponível: " + contaService.obterSaldo());
        System.out.println("  ─────────────────────────────────────");
    }

    public void realizarDeposito() {
        System.out.print("\n  Valor do depósito: R$ ");
        try {
            BigDecimal valor = new BigDecimal(scanner.nextLine().trim().replace(",", "."));
            contaService.realizarDeposito(new Dinheiro(valor));
            System.out.println("  ✔ Depósito realizado com sucesso!");
            System.out.println("  Novo saldo: " + contaService.obterSaldo());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("  ✘ Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("  ✘ Valor inválido. Informe um número válido.");
        }
    }

    public void realizarSaque() {
        System.out.print("\n  Valor do saque: R$ ");
        try {
            BigDecimal valor = new BigDecimal(scanner.nextLine().trim().replace(",", "."));
            contaService.realizarSaque(new Dinheiro(valor));
            System.out.println("  ✔ Saque realizado com sucesso!");
            System.out.println("  Saldo atual: " + contaService.obterSaldo());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("  ✘ Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("  ✘ Valor inválido. Informe um número válido.");
        }
    }

    public void exibirMovimentacoes() {
        List<Movimentacao> movimentacoes = contaService.obterMovimentacoes();

        System.out.println("\n  ════════════════════════════════════════");
        System.out.println("       HISTÓRICO DE MOVIMENTAÇÕES");
        System.out.println("  ════════════════════════════════════════");

        if (movimentacoes.isEmpty()) {
            System.out.println("  Nenhuma movimentação registrada.");
        } else {
            for (Movimentacao mov : movimentacoes) {
                System.out.printf("  [%s]  %-12s  %s%n",
                        mov.getDataHora().format(FORMATTER),
                        mov.getTipo(),
                        mov.getValor());
            }
        }

        System.out.println("  ════════════════════════════════════════");
    }
}
