package Exercicio7;

public class ContaBancaria {
    private double saldo=0.0;
    public void depositar(double valor){
        saldo=saldo+valor;
        System.out.println("Depósito feito!");
    }
    public void sacar(double valor){
        if(valor<=saldo){
            saldo=saldo-valor;
            System.out.println("Saque efetuado!");
        }else{
            System.out.println("Saldo insuficiente!");
        }
    }
    public void getSaldo(){
        System.out.println("Saldo atual: R$"+saldo+"!");
    }
}
