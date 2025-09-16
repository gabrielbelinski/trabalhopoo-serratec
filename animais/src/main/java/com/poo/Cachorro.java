package com.poo;

public class Cachorro extends Animal{
    public Cachorro() {
        super("Cachorro", "auau", 'M');
    }

    @Override
    protected void comer() {
        System.out.println("Comendo ração...");
    }

}
