
import java.util.ArrayList;
import java.util.Scanner;


/**
 * Player
 */
public class Player {
    private int conta;
    public ArrayList<Integer> CartasNaMao= new ArrayList<>();
    int aposta;

    public Player(){
        this.conta=500;
    }

    public int getConta(){
        return this.conta;
    }

    public void setConta(int conta){
        this.conta=conta;
    }

    //CONTABILIZA AS APOSTAS DO PLAYER
    public int Aposta(Scanner teclado){
        System.out.print("Digite o valor da sua aposta para essa rodada: ");
        this.aposta=teclado.nextInt();
        while(this.aposta> getConta() || aposta<0){
            System.out.println("Valor invalido");
            System.out.print("Digite o valor da sua aposta para essa rodada: ");
            this.aposta=teclado.nextInt();
                
        }
        System.out.printf("\nSua aposta foi de:R$"+ aposta +"\n");
        this.conta-=aposta;
        return aposta;
    }

    //RECEBE A CARTA QUE FOI TIRADA DO BARALHO
    public void ReceiveCard(int temp){
        CartasNaMao.add(temp);
    }

    
}