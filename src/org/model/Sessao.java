package org.model;

import java.time.LocalDateTime;

public class Sessao {
    private Filme filme;
    private Sala sala;
    private LocalDateTime horarios;
    private int ingressosVendidos;

    public Sessao (){
        this.filme=null;
        this.sala=null;
        this.horarios= null;
        this.ingressosVendidos= 0;

    }
    public Sessao(Filme filme, Sala sala, LocalDateTime horarios, int ingressosVendidos){
        this.filme=filme;
        this.sala=sala;
        this.horarios=horarios;
        this.ingressosVendidos=ingressosVendidos;

    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public Sala getSala() {

        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public LocalDateTime getHorarios() {
        return horarios;
    }

    public void setHorarios(LocalDateTime horarios) {
        this.horarios = horarios;
    }

    public int getIngressosVendidos() {
        return ingressosVendidos;
    }

    public void setIngressosVendidos(int ingressosVendidos) {
        this.ingressosVendidos = ingressosVendidos;
    }
}
