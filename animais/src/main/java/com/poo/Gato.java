package com.poo;

public class Gato extends Animal {
    public Gato() {
        super("Gato", "miau", 'M');
    }
    @Override
    protected void comer() {
        System.out.println("Comendo ração...");
    }

}
