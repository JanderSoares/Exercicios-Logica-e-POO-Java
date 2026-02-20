package Exercicio9;

public class Circulo extends FormaGeometrica{
    private double raio;
    public Circulo(double raio){
        this.raio=raio;
    };
    public double calcularArea(){
        return 3.14*this.raio*this.raio;
    }
}
