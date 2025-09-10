package org.model;

public class Sala {
    private int salas;
    private int numero;

    public Sala(){
        this.salas= 0;
        this.numero= 0;
    }
    public Sala(int salas, int numero){
        this.salas= salas;
        this.numero= numero;

    }

    public int getSalas() {
        return salas;
    }

    public void setSalas(int salas) {
        this.salas = salas;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
}
