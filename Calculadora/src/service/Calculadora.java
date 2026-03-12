package service;

import model.Operation;
import util.History;

import java.util.Scanner;

public class Calculadora {
    private  int num1 = 0;
    private int num2 = 0;

    Scanner scn = new Scanner(System.in);
    History history = new History();


    public void menu(){
        System.out.println("""
                \nMenu(Calculo sem virgula):
                1 - Soma
                2 - Subtração
                3 - Multiplicação
                4 - Divisão
                5 - Mostrar histórico
                6 - Apagar histórico
                0 - Sair
                """);
    }
    public int soma(){
        System.out.printf("Digite o primeiro numero: ");
        num1 = scn.nextInt();

        System.out.printf("Digite o segundo numero: ");
        num2 = scn.nextInt();

        int resultado = num1 + num2;

        Operation op = new Operation(num1, num2, "+", resultado);
        history.add(op);
        return resultado;
    }
    public int sub(){
        System.out.printf("Digite o primeiro numero: ");
        num1 = scn.nextInt();

        System.out.printf("Digite o segundo numero: ");
        num2 = scn.nextInt();
        int resultado = num1 - num2;
        Operation op = new Operation(num1, num2, "-", resultado);
        history.add(op);
        return resultado;
    }
    public int mult(){
        System.out.printf("Digite o primeiro numero: ");
        num1 = scn.nextInt();

        System.out.printf("Digite o segundo numero: ");
        num2 = scn.nextInt();
        int resultado = num1 * num2;
        Operation op = new Operation(num1, num2, "*", resultado);
        history.add(op);
        return resultado;

    }
    public int div() {
        System.out.printf("Digite o primeiro numero: ");
        num1 = scn.nextInt();

        System.out.printf("Digite o segundo numero: ");
        num2 = scn.nextInt();
        if (num2 == 0) {
            System.out.println("Erro:Divisao por 0");
        }
        int resultado = num1 / num2;
        Operation op = new Operation(num1, num2, "/", resultado);
        history.add(op);
        return resultado;
    }
    public void mostrarHistorico(){
        history.mostrar();
    }
}
