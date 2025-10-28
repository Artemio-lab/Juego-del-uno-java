package com.example.juegodeuno;

import java.util.ArrayList;

public class Mano {

    private ArrayList<Carta> cartas;

    public  Mano(ArrayList<Carta> cartas) {
        this.cartas=cartas;
    }

    public Mano(){
        cartas=new ArrayList<>();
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

    public void quitarCarta(Carta carta) {
        cartas.remove(carta);
    }
    public void agregarCarta(Carta carta) {
        cartas.add(carta);
    }
    public ArrayList<Carta> getCartas() {
        return cartas;
    }
    public void setCartas(ArrayList<Carta> cartas) {
        this.cartas = cartas;
    }
}
