package org.model;

import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private String nome;
    private List<Sala> salas;
    private List<Filme> filmes;

    public Cinema() {
        this.salas = new ArrayList<>();
        this.filmes = new ArrayList<>();
    }

    public Cinema(String nome) {
        this.nome = nome;
        this.salas = new ArrayList<>();
        this.filmes = new ArrayList<>();
    }

    public void adicionarSala(Sala sala) { salas.add(sala); }

    public void adicionarFilme(Filme filme) { filmes.add(filme); }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public List<Sala> getSalas() { return salas; }
    public List<Filme> getFilmes() { return filmes; }
}

