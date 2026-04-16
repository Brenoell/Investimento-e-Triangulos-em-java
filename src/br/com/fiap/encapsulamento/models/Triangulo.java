package br.com.fiap.encapsulamento.models;

public class Triangulo {

    private double x;
    private double y;
    private double z;

    public double getX(){
        return x;
    }
    public void setX(Double x){
        if(x<0){
            System.out.println("Não é permitido numero negativo, vai vira positivo");
            x = x * -1;
        }
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getZ() {
        return z;
    }

    public void setZ(double z) {
        this.z = z;
    }

    public String valida(){
        if (x < y + z && y < x + z && z < x + y) {

            // equilátero
            if (x == y && y == z) {
                return "Triângulo Equilátero";
            }

            // isósceles
            else if (x != y && x != z && y != z){
                return "Triângulo escaleno";
            }

            // escaleno
            else {
                return "Triângulo Escaleno";
            }

        } else {
            return "Os valores não formam um triângulo";
        }

    }

}
