package com.example.juegodeuno;

public class Carta {

private String url;
private  String reverse;
private String color;
private int valor;
private boolean esEspecial;

public Carta(String url, String color, int valor) {
    this.url = url;
    this.color = color;
    this.valor = valor;
    darPoder(valor);
}

public void darPoder(int valor) {
    if(valor>9){
        esEspecial=true;
    }
}

public boolean esJugable(Carta cartaUNO) {
    boolean esJugable=false;
    if(cartaUNO.getValor()==valor || cartaUNO.getColor().equals(color) || cartaUNO.getColor().equals("black")){
        esJugable=true;
    }
    return esJugable;
}

public int devolverPoder(){
    if(esEspecial){
        switch  (valor){
            case 10:
                return 1; //es igual a +2
            case 11:
                return 2;//es igual a +4
            case 12:
                return 3;//es igual a reverse
            case 13:
                return 4;//es igual a skip
            case 14:
                return 5;//es igual a cambio de color
        }
    }
    return 0;
}

@Override
public String toString() {
    return color + " " +valor+" "+ esEspecial;
}

public String getUrl() {
    return url;
}
public void setUrl(String url) {
    this.url = url;
}
public String getColor() {
    return color;
}
public void setColor(String color) {
    this.color = color;
}
public int getValor() {
    return valor;
}
public void setValor(int valor) {
    this.valor = valor;
}
public String getReverse() {
    return reverse;
}
public void setReverse(String reverse) {
    this.reverse = reverse;
}
public boolean esEspecial() {
    return esEspecial;
}
}
