package com.poo;

public abstract class Animal {
    private String nome, som;
    private char substantivo;

    public Animal(String nome, String som, char substantivo) {
        this.nome = nome;
        this.som = som;
        this.substantivo = substantivo;
    }

    public String getEstrofe() {
        return "Lá em casa tinha " + (substantivo == 'M' ? "um " : "uma ") + nome.toLowerCase();
    }

    @Override
    public String toString() {
        return "E " + (substantivo == 'M' ? "o " : "a " ) + nome.toLowerCase() + " " + som;
    }

    protected abstract void comer();
}
