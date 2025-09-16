package com.poo;

import java.util.ArrayList;

public class Musica {
    ArrayList <Animal> animais = new ArrayList<>();
    

    public Musica() {
        animais.add(new Pintinho());
        animais.add(new Galo());
        animais.add(new Galinha());
        animais.add(new Cachorro());
        animais.add(new Gato());
    }

    public void cantar() {
        for(Animal animal : animais) {
            for(int i = 0; i < 2; i++)
                System.out.println(animal.getEstrofe());
            
            for(int j = animais.indexOf(animal); j >= 0; j--){
                System.out.println(animais.get(j));
                if(j == 0){
                    for(int k = 1; k <= 3; k++)
                        System.out.println(animais.get(0));
                }

            }
        
            }
        }
    }
