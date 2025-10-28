package com.example.juegodeuno;

import java.util.ArrayList;
import java.util.Random;

public class Mazo {
    private ArrayList<Carta> cartas;

    public Mazo() {
        cartas = new ArrayList<>();
        llenar();
    }

    public void llenar(){
        String [] color = {"amarilla", "azul","rojo","verde"};
        for(int l=0;l<2;l++) {
            for (int i = 0; i < color.length; i++) {
                for (int j = 0; j < 10; j++) {
                    cartas.add(new Carta("carta_" + color[i] + "_" + j + ".PNG", color[i], j));
                }
                cartas.add(new Carta("Carta_" + color[i] + "_+2.PNG", color[i], 10));
                cartas.add(new Carta("carta_" + color[i] + "_reverse.PNG", color[i], 12));
                cartas.add(new Carta("carta_" + color[i] + "_skip.PNG", color[i], 13));
            }
            cartas.add(new Carta("carta_" + "negra" + "_+4.PNG", "black", 11));
            cartas.add(new Carta("carta_" + "negra" + "_+4.PNG", "black", 11));
            cartas.add(new Carta("carta_" + "negra" + "_cambioDeColor.PNG", "black", 14));
            cartas.add(new Carta("carta_" + "negra" + "_cambioDeColor.PNG", "black", 14));
        }
    }



    public void barajear(){
        Random rnd = new Random();
        for(int i = 0;i<cartas.size();i++){
            int posicion = rnd.nextInt(cartas.size());
            Carta temp = cartas.get(i);
            cartas.set(i,cartas.get(posicion));
            cartas.set(posicion, temp);
        }
    }

    public ArrayList<Carta> darCartas(int n){
        ArrayList<Carta> cartas = new ArrayList<>();
        for(int i = 0;i<n;i++){
            Carta carta = this.cartas.removeFirst();
            cartas.add(carta);
        }
        return cartas;
    }

    public boolean estaVacio(){
        boolean estaVacio=false;
        for(int i = 0;i<cartas.size();i++){
            if(cartas.get(i)==null){
                estaVacio=true;
            }
        }
        return estaVacio;
    }

    public Carta darCarta(){
        return this.cartas.removeFirst();
    }
    public ArrayList<Carta> getCartas() {
        return cartas;
    }
    public void setCartas(ArrayList<Carta> cartas) {
        this.cartas = cartas;
    }
}
