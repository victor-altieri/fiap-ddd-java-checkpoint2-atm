package br.com.fiap.bank.atm.infrastructure;

import br.com.fiap.bank.atm.model.entities.Conta;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ContaRepository {

    private List<Conta> contas;

    public ContaRepository() {
        this.contas = new ArrayList<>();
    }

    public void salvar(Conta conta) {
        contas.add(conta);
    }

    public Optional<Conta> buscarPorId(UUID id) {
        return contas.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public List<Conta> listarTodas() {
        return new ArrayList<>(contas);
    }
}
