package Exercicio2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Ano: ");
        int ano=sc.nextInt();
        if((ano%4==0&&ano%100!=0)||ano%400==0){
            System.out.println("O ano inserido é bissexto!");
        }else{
            System.out.println("O ano inserido não é bissexto!");
        }
    }
}
