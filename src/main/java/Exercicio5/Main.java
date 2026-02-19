package Exercicio5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        boolean acertou=false;
        int s;
        int senha=1234;
        do{
            System.out.print("Digite a senha: ");
            s=sc.nextInt();
            if(s==senha){
                System.out.println("Senha correta!");
                acertou=true;
            }else{
                System.out.println("Senha incorreta!");
            }
        }while(!acertou);
    }
}
