package service;

public class ValidadorTriangulo {

    public static boolean areValoresValidos(double lado1,double lado2,double lado3){
        return lado1 > 0 && lado2 > 0 && lado3 > 0;
    }

    public static boolean isTriangulo(double lado1, double lado2 , double lado3){
        return lado1 + lado2 > lado3;
    }

}
