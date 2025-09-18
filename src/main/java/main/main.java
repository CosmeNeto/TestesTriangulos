package main;

import model.TiposTriangulo;
import model.Triangulo;
import service.ClassificadorTriangulo;
import service.ValidadorTriangulo;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== CLASSIFICADOR DE TRIÂNGULOS ===");
        System.out.print("Digite o lado 1: ");
        double a = sc.nextDouble();

        System.out.print("Digite o lado 2: ");
        double b = sc.nextDouble();

        System.out.print("Digite o lado 3: ");
        double c = sc.nextDouble();

        if (!ValidadorTriangulo.areValoresValidos(a, b, c)) {
            System.out.println("Os lados devem ser maiores que zero!");
            return;
        }

        Triangulo t = new Triangulo(a, b, c);

        if (!ValidadorTriangulo.isTriangulo(t.getLado1(), t.getLado2(), t.getLado3())) {
            System.out.println("Os valores informados NÃO formam um triângulo");
            return;
        }

        TiposTriangulo tipo = ClassificadorTriangulo.determinarTipoTriangulo(
                t.getLado1(), t.getLado2(), t.getLado3()
        );

        System.out.println("✅ Resultado: " + tipo.getDescricao());
    }}
