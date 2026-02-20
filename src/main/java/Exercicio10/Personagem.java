package Exercicio10;

public class Personagem {
    private String nome;
    private int vida=100;
    public void setNome(String n){
        this.nome=n;
    }
    public void atacar(int dano){
        this.vida=this.vida-dano;
        if(this.vida<0){
            this.vida=0;
        }
    }
    public int getVida(){
        return this.vida;
    }
}
