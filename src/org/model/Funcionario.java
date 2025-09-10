package org.model;

import java.time.LocalDateTime;

public class Funcionario {
    private String nome;

    public Funcionario() {}

    public Funcionario(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean venderIngresso(Cliente cliente, Sessao sessao, Ingresso ingresso) {
        if (sessao.estaEncerrada() || sessao.getIngressosDisponiveis() <= 0) {
            return false; // não é possível vender
        }
        sessao.setIngressosVendidos(sessao.getIngressosVendidos() + 1);
        ingresso.setSessao(sessao);
        ingresso.setCliente(cliente);
        return true;
    }
}
