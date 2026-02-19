package Exercicio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("   Cálculo do IMC   ");
        System.out.println("Digite o seu peso: ");
        double peso=sc.nextDouble();
        System.out.println("Digite sua altura: ");
        double altura=sc.nextDouble();
        double imc=peso/(altura*altura);
        System.out.println();
        if(imc<18.5){
            System.out.println("Resultado: Abaixo do peso.");
        }else if(imc<25){
            System.out.println("Resultado: Peso normal.");
        }else if(imc<30){
            System.out.println("Resultado: Sobrepeso.");
        }else{
            System.out.println("Resultado: Obesidade.");
        }
        System.out.println("IMC: "+imc);
        System.out.println();
    }
}
