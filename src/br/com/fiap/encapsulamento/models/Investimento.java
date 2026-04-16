package br.com.fiap.encapsulamento.models;

public class Investimento {
    private double valor;
    private String tipo;

    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    public String getTipo(){
        return tipo;
    }

    public void setValor(double valor){
        this.valor = valor;
    }

    public Double getValor(){
        return valor;
    }

    public double correcao(){
        if (tipo.equalsIgnoreCase("Poupança")){
            return valor * 1.03;
        }
        else if (tipo.equalsIgnoreCase("Fundos de Renda Fixa")){
            return valor * 1.04;
        }
        else {
            return valor;
        }
    }




}
