package Exercicio6;

public class Main {
    public static void main(String[] args) {
        Carro carro1=new Carro("Fusca","1n2n",1991);
        Carro carro2=new Carro("Ferrari","22nn",2018);
        System.out.println("Carro 1:");
        carro1.exibirDados();
        System.out.println();
        System.out.println("Carro 2:");
        carro2.exibirDados();
    }
}
