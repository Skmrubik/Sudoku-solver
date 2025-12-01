package com.example.Horrified.controller;

import java.util.ArrayList;
import java.util.List;

public class Casilla {
    char valor;
    boolean[] posibles;
    boolean fijo;

    public Casilla(){
        valor = ' ';
        fijo = false;
        posibles = new boolean[]{false, true, true, true,true, true, true, true, true, true};
    }

    public void posibleAFalse(int valor){
        posibles[valor]=false;
    }

    public List<Character> getPosiblesValores(){
        List<Character> posiblesValores = new ArrayList<>();
        for(short i=0; i<10; i++){
            if (posibles[i]){
                posiblesValores.add((char) (i + '0'));
            }
        }
        return posiblesValores;
    }
    
    public char getValor() {
        return valor;
    }

    public void setValor(char valor) {
        this.valor = valor;
    }

    public boolean isFijo() {
        return fijo;
    }

    public void setFijo(boolean fijo) {
        this.fijo = fijo;
    }
}
