package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Triangulo {

    private double lado1;
    private double lado2;
    private double lado3;

    public double getLado1() {
        return lado1;
    }

    public void setLado1(double lado1) {
        this.lado1 = lado1;
    }

    public double getLado2() {
        return lado2;
    }

    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }

    public double getLado3() {
        return lado3;
    }

    public void setLado3(double lado3) {
        this.lado3 = lado3;
    }

    public Triangulo(double a, double b, double c){
        ordenarLados(a, b ,c);
    }

    private void ordenarLados(double a, double b, double c){
        ArrayList<Double> lados = new ArrayList<>();

        lados.add(a);
        lados.add(b);
        lados.add(c);

        Collections.sort(lados);

        lado1 = lados.get(0);
        lado2 = lados.get(1);
        lado3 = lados.get(2);
    }

}
