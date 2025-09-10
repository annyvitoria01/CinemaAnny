package org.model;

public class Cliente {
    protected String nome;
    String CPF;

    public Cliente() {
        this.nome ="";
        this.CPF = "";
    }
    public Cliente(String nome, String CPF) {
        this.nome =nome;
        this.CPF =CPF;
    }
}
