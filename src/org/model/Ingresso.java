package org.model;

import java.time.LocalDateTime;

public class Ingresso {
    private Sessao sessao;
    private Cliente cliente;
    private String tipo; // "meio" ou "inteiro"

    public Ingresso() {}

    public Ingresso(Sessao sessao, Cliente cliente, String tipo) {
        this.sessao = sessao;
        this.cliente = cliente;
        this.tipo = tipo;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
