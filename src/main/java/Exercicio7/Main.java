package Exercicio7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("     Conta Bancária     ");
        boolean sair=false;
        int escolha;
        Scanner sc=new Scanner(System.in);
        double valor;
        ContaBancaria conta=new ContaBancaria();
        while(!sair){
            System.out.println("1 - Depositar\n2 - Sacar\n3 - Consultar saldo\n4 - Sair");
            escolha=sc.nextInt();
            if(escolha==1){
                System.out.print("Digite o valor: ");
                valor=sc.nextDouble();
                conta.depositar(valor);
            }else if(escolha==2){
                System.out.print("Digite o valor: ");
                valor=sc.nextDouble();
                conta.sacar(valor);
            }else if(escolha==3){
                conta.getSaldo();
            }else{
                sair=true;
                System.out.println("Atendimento finalizado!");
            }
        }
    }
}
