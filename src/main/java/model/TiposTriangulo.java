package model;

public enum TiposTriangulo {

    EQUILATERO("E EQUILATERO!!! Todos os lados iguais"),
    ISOSCELES("E ISOCELES!!! Dois lados iguais"),
    ESCALENO("E ESCALENO!!! Todos os lados diferentes");

    private String descricao;

    TiposTriangulo(String descricao) {
        this.descricao = descricao;
    }


    public String getDescricao() {
        return descricao;
    }
}
