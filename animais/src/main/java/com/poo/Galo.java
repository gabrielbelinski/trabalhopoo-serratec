package com.poo;

public class Galo extends Animal {
    public Galo() {
        super("Galo", "cocoricó", 'M');
    }
    @Override
    protected void comer() {
        System.out.println("Ciscando folhas...");
    }

}
