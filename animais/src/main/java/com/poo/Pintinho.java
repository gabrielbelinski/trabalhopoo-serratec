package com.poo;

public class Pintinho extends Animal {
    public Pintinho() {
        super("Pintinho", "piu", 'M');
    }

    @Override
    protected void comer() {
        System.out.println("Ciscando ração");
    }

}
