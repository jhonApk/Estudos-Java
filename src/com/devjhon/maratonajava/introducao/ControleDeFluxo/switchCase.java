package com.devjhon.maratonajava.introducao.ControleDeFluxo;

import java.util.Scanner;

public class switchCase {
    public static void main(String[] args) {
        diasDaSemana();
    }


    public static void switchCase(){
        int mes = 1;
        switch (mes){
            case 1: System.out.println("Janeiro");
                break;
            case 2: System.out.println("Fevereiro");
                break;
            case 3: System.out.println("Março");
                break;
        }
    }


    public static void diasDaSemana() {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe um numero: ");
        int numero = entrada.nextInt();

        switch(numero){
            case 1:
                System.out.println("Segunda");
                break;
            case 2:
                System.out.println("Terça");
                break;
            case 3:
                System.out.println("Quarta");
                break;
        }
    }
}
