package service;

import model.TiposTriangulo;

public class ClassificadorTriangulo {

    public static TiposTriangulo determinarTipoTriangulo(double lado1, double lado2, double lado3) {
        if (saoTodosLadosIguais(lado1, lado3)) {
            return TiposTriangulo.EQUILATERO;
        } else if (temDoisLadosIguais(lado1, lado2, lado3)) {
            return TiposTriangulo.ISOSCELES;
        } else {
            return TiposTriangulo.ESCALENO;
        }
    }


        private static boolean saoTodosLadosIguais ( double lado1, double lado3){
            return Double.compare(lado1, lado3) == 0;
        }

        private static boolean temDoisLadosIguais(double lado1, double lado2, double lado3) {
            return Double.compare(lado1, lado2) == 0 || Double.compare(lado2,lado3) == 0;
        }
}


