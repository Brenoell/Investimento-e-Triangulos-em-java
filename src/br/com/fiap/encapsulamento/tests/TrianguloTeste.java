package br.com.fiap.encapsulamento.tests;


import br.com.fiap.encapsulamento.models.Triangulo;


public class TrianguloTeste {
    static void main() {

        Triangulo triangulo = new Triangulo();

        triangulo.setX(3.0);
        triangulo.setY(4);
        triangulo.setZ(5);

        System.out.println(triangulo.valida());

    }

}
