package Exercicio3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(numero+" x "+i+" = "+numero*i);
        }
    }
}
