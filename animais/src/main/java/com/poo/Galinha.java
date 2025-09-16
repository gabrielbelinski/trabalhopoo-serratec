package com.poo;

public class Galinha extends Animal {
    public Galinha() {
        super("Galinha", "có", 'F');
    }
    @Override
    protected void comer() {
        System.out.println("Ciscando milho...");
    }
}
