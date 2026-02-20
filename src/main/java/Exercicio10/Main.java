package Exercicio10;

public class Main {
    public static void main(String[] args) {
        int fim=0;
        int dano;
        Guerreiro g=new Guerreiro();
        Monstro m=new Monstro();
        g.setNome("Oponente 1");
        m.setNome("Oponente 2");
        while(fim==0){
            dano=(int)(30*Math.random());
            if(2*Math.random()<=1){
                m.atacar(dano);
                System.out.println("Guerreiro causou "+dano+" de dano! Monstro tem "+m.getVida()+" de vida.");
                if(m.getVida()==0){
                    fim=1;
                    System.out.println("Fim de batalha! Guerreiro venceu.");
                }
            }else{
                g.atacar(dano);
                System.out.println("Monstro causou "+dano+" de dano! Guerreiro tem "+g.getVida()+" de vida.");
                if(g.getVida()==0){
                    fim=1;
                    System.out.println("Fim de batalha! Monstro venceu.");
                }
            }
        }
    }
}
