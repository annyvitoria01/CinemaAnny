package org.model;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // Criando cinema
        Cinema cinema = new Cinema("CineTop");

        // Criando salas
        Sala sala1 = new Sala(1, 50);
        Sala sala2 = new Sala(2, 30);
        cinema.adicionarSala(sala1);
        cinema.adicionarSala(sala2);

        // Criando filmes
        Filme filme1 = new Filme("Matrix", 136);
        Filme filme2 = new Filme("Inception", 148);
        cinema.adicionarFilme(filme1);
        cinema.adicionarFilme(filme2);

        // Criando sessões
        Sessao sessao1 = new Sessao(filme1, sala1, LocalDateTime.now().plusHours(2));
        Sessao sessao2 = new Sessao(filme2, sala2, LocalDateTime.now().plusHours(3));

        // Criando clientes
        Cliente cliente1 = new Cliente("Anny", "anny@email.com");

        // Criando funcionário
        Funcionario funcionario = new Funcionario("João");

        // Vendendo ingresso
        boolean sucesso = funcionario.venderIngresso(sessao1, cliente1, "meio");
        System.out.println("Ingresso vendido com sucesso? " + sucesso);

        System.out.println("Sessão de " + sessao1.getFilme().getTitulo() + " tem " + sessao1.getIngressos().size() + " ingresso(s).");
    }
}
