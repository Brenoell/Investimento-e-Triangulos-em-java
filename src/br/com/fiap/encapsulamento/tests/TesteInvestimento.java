package br.com.fiap.encapsulamento.tests;

import br.com.fiap.encapsulamento.models.Investimento;

import java.util.Scanner;

public class TesteInvestimento {
    static void main() {
        Scanner leitor = new Scanner(System.in);
        Investimento investimento = new Investimento();

        System.out.println("Digite o valor do investimento: ");
        investimento.setValor(leitor.nextDouble());

        leitor.nextLine();

        System.out.println("Digite o tipo (Poupança ou Fundos de Renda Fixa): ");
        investimento.setTipo(leitor.next());

        double valorCorrigido = investimento.correcao();

        System.out.println("Valor Inicial = " + investimento.getValor());
        System.out.println("Valor corrigido = " + valorCorrigido);
    }
}
