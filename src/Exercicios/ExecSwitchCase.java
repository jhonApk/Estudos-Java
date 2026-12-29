package Exercicios;

import java.util.Scanner;

public class ExecSwitchCase {
    public static void main(String[] args) {
        DiasdaSemana();
    }


    //Dados os valores de  1 a 7, imprima se é dia útil ou final de semana
    //sendo que 1 é domingo

    public static void DiasdaSemana(){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o número de 1 a 7");
        int diaSemana = entrada.nextInt();

        if (diaSemana >=1 && diaSemana <=7){
            switch (diaSemana){
                case 1:
                    System.out.println("Domingo");
                    break;
                case 2:
                    System.out.printf("Segunda");
                    break;
                case 3:
                    System.out.println("Terça");
                    break;
                case 4:
                    System.out.println("Quarta");
                    break;
                case 5:
                    System.out.println("Quinta");
                    break;
                case 6:
                    System.out.println("Sexta");
                    break;
                case 7:
                    System.out.println("Sabado");
                    break;
            }
        }else {
            System.out.println("Opção incorreta");
        }
    }
}
