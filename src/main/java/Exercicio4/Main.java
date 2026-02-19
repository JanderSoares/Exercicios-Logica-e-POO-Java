package Exercicio4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int numero=(int)(Math.random() * 100);
        boolean acertou=false;
        Scanner sc=new Scanner(System.in);
        int palpite;
        System.out.println("!!!  Tente acertar o número secreto  !!!");
        while(!acertou){
            System.out.print("Palpite: ");
            palpite=sc.nextInt();
            if(palpite==numero){
                acertou=true;
                System.out.println("Parabéns!!!\nVocê acertou o número "+numero);
            }else{
                if(palpite>numero){
                    System.out.println("O número é menor.");
                }else{
                    System.out.println("O número é maior.");
                }
            }
        }
    }
}
