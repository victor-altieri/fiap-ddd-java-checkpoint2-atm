package br.com.fiap.bank.atm.model.entities;

import br.com.fiap.bank.atm.model.enumeration.TipoMovimentacao;
import br.com.fiap.bank.atm.model.valueobjects.Dinheiro;

import java.time.LocalDateTime;

public class Movimentacao extends BaseEntity{
    private LocalDateTime dataHora;
    private Dinheiro valor;
    private TipoMovimentacao tipo;

    public Movimentacao(Dinheiro valor, TipoMovimentacao tipo) {
        super();
        this.dataHora = LocalDateTime.now();
        this.tipo = tipo;
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public Dinheiro getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Movimentacao other = (Movimentacao) obj;
        return getId().equals(other.getId());
    }

}
