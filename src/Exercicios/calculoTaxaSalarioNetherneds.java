package Exercicios;

import java.util.Scanner;

public class calculoTaxaSalarioNetherneds {
    public static void main(String[] args) {
        Taxas();
    }



    public static void Taxas(){
        double minTax = 9.70 / 100;
        double medTax = 37.35/ 100;
        double maxTax = 49.50/ 100;

        Scanner entradaSalario = new Scanner(System.in);

        System.out.printf("Qual seu salario?");
        double salario = entradaSalario.nextDouble();

        if (salario > 0 && salario <= 34712){
            System.out.println("Seu salario é " + salario + " e a taxa aplicada é " + minTax);
            System.out.println("Salario liquido: "+ (salario*minTax));
        }else if(salario >= 3713 && salario <= 68507){
            System.out.println("Seu salario é " + salario + " e a taxa aplicada é " + medTax);
            System.out.println("Salario liquido: "+ (salario *medTax));
        }else if(salario > 68508){
            System.out.println("Seu salario é " + salario + " e a taxa aplicada é " + medTax);
            System.out.println("Salario liquido:  "+ (salario*maxTax));
        }


        entradaSalario.close();
    }
}
