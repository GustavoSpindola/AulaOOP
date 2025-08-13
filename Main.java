/*public class Main {

    /*public static void main(String[] args) {
       
        Monstro monstro1 = new Monstro();
        monstro1.nome = "Exemplo";
        monstro1.vida = 10;

        monstro1.Rugir();
    }

} */

public class Main {

    public static void main(String[] args) {
        
         Jogador jogador1 = new Jogador();

        jogador1.nome = "ex 1";
        jogador1.nivel = 00;
        jogador1.pontuacao = 10;
        jogador1.SubirNivel();

        Jogador jogador2 = new Jogador();
        jogador2.nome = "ex 2";
        jogador2.pontuacao = 00;
        jogador2.nivel = 12;
        jogador2.SubirNivel();
        
        if (jogador1.nivel > jogador2.nivel) {
            System.out.println("o Jogador 1 subiu de nivel");
        }
        else{
            System.out.println("o Jogador 2 Subiu de nível!");
        }

    }
}