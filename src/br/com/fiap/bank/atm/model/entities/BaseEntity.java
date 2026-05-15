package br.com.fiap.bank.atm.model.entities;

import java.time.LocalDate;
import java.util.UUID;

public abstract class BaseEntity {
    protected final UUID id;
    protected final LocalDate dataCriacao;
    protected LocalDate dataAtualizacao;

    //constructor
    public BaseEntity(){
        this.id = UUID.randomUUID();
        this.dataCriacao = LocalDate.now();
    }

    //getters
    public LocalDate getDataAtualizacao() {
        return dataAtualizacao;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public UUID getId() {
        return id;
    }

    //setter
    public void setDataAtualizacao(LocalDate dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

}
