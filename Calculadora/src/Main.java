import service.Calculadora;
import util.History;

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        Calculadora cal = new Calculadora();
        History h = new History();
        var option = 1;
        while(option != 0){
            try{
                cal.menu();
                System.out.println("Digite a opcao desejada: ");
                option = scn.nextInt();
                switch (option){
                    case 1:
                        cal.soma();
                        break;
                    case 2:
                        cal.sub();
                        break;
                    case 3:
                        cal.mult();
                        break;
                    case 4:
                        cal.div();
                        break;
                    case 5:
                        cal.mostrarHistorico();
                        break;
                    case 6:
                        h.clear();
                        break;
                }
            }catch (ArithmeticException ari){
                System.out.printf("Erro:Divisao por 0");
                System.out.printf(ari.getMessage());
            }
            System.out.printf("Deseja continuar? Digite 0 para sair ou 1 para continuar: ");
            option = scn.nextInt();

        }

    }
}