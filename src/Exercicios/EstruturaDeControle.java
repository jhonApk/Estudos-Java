package Exercicios;

import javax.crypto.spec.PSource;
import java.util.Scanner;

public class EstruturaDeControle {
    public static void main(String[] args) {
        imparPares();
    }


    public static void tabuada(){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Entre cum um numero: ");
        int numero = entrada.nextInt();

        if (numero != 0){
            for (int i=1; i <=10; i++){
                System.out.println("Resultado: " + numero +  " x " + i + " = "  + numero * i);
            }
        }



    }

    public static void imc(){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe sua altura: ");
        double altura = entrada.nextDouble();
        System.out.println("Informe seu peso: ");
        double peso = entrada.nextDouble();


        double imc = (peso/(altura*altura));

        if (imc <= 18.5){
            System.out.println("Abaixo do Peso " + imc);
        } else if (imc >= 18.6 && imc <= 24.9) {
            System.out.println("Peso ideal " + imc);
        }else if (imc >= 25.0 && imc <= 29.9){
            System.out.println("Levemente acima do peso " + imc);
        } else if (imc >= 30 && imc <= 34.9) {
            System.out.println("Obesidade grau 1 " + imc);
        }else if (imc >= 35.0 && imc <= 39.9){
            System.out.println("Obesidade Grau 2 (Severa) " + imc);
        }else if (imc > 40){
            System.out.println("Obesidade Grau 3 (Mórbida) " + imc);
        }else {
            System.out.println("Insira as informações corretas !!");
        }

    }


    public static void imparPares() {
        Scanner entradaUsuario = new Scanner(System.in);


        System.out.println("Entre com o primeiro número: ");
        int primeiroNumero = entradaUsuario.nextInt();
        System.out.println("Entre com o segundo numero, (maior que o primeiro): ");
        int segundoNumero = entradaUsuario.nextInt();

        if (primeiroNumero < segundoNumero) {

            System.out.println("Escolha uma opção: \n" +
                    "1 - Número Pares \n" +
                    "2 - Números impares");

            int opcao = entradaUsuario.nextInt();

            switch (opcao) {
                case 1 -> {
                    for (int i = primeiroNumero; i < segundoNumero; i++) {
                        if (i % 2 == 0) {
                            System.out.println("Numero par: " + i);
                        }
                    }
                }
                case 2 -> {
                    for (int i = primeiroNumero; i < segundoNumero; i++) {
                        if (i % 2 != 0) {
                            System.out.println("Número impar: " + i);
                        }
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        }else {
            System.out.println("O primeiro precisa se menor que o segundo! ");
        }

    }
}
