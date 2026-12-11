
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * Dealer
 */
public class Dealer {
 
    Random random= new Random();
    String resultado;
    String resposta;

    //Construtor
    public Dealer(){}

    
    //TIRA AS CARTAS DO BARALHO PARA ENTREGAR
    public int DealCards(ArrayList<Integer> baralho){
        int carta = random.nextInt(baralho.size());
        int temp= baralho.remove(carta);
        return temp;
    }

    //Vai servir pra fazer a soma tanto do player quanto do dealer
    public int contarCartas(ArrayList<Integer> Cartas){
        int soma=0;
        int numAses=0;
        for(int carta : Cartas){
            soma+=carta;
            if(carta==11)
                numAses++;
        }
        //Aqui tem relação com uma regra em que se tiver +21 e algum ás, o as vira 1 ponto ao inves de 11
        while(soma>21 && numAses>0){
            soma-=10;
            numAses--;
        }

        return soma;
    }

    //DA AS CARTAS PARA ELE MESMO
    public void viraCarta(ArrayList<Integer> baralho, ArrayList<Integer> cartasMesa){
        int carta = random.nextInt(baralho.size());
        int temp= baralho.remove(carta);
        cartasMesa.add(temp);
    }


    //ENTREGA AS PRIMEIRAS RODADAS DE CARTAS, INICIALIZA O JOGO
    public void entregarCartasIniciais(ArrayList<Integer> baralho, Player player, ArrayList<Integer> cartasMesa, Scanner teclado){
        //1a rodada de dar cartas
        player.ReceiveCard(this.DealCards(baralho));

        //ADICIONA DIRETO NO ARRAYLIST DO DEALER
        cartasMesa.add(this.DealCards(baralho));

        //2a rodada de dar cartas
        player.ReceiveCard(this.DealCards(baralho));
        cartasMesa.add(this.DealCards(baralho));
        
        System.out.println("Cartas da mesa: ["+ cartasMesa.get(0)+" , ?]");
        System.out.println("Suas cartas atuais: " + player.CartasNaMao);


        if(contarCartas(player.CartasNaMao)<21){
            System.out.println("Voce quer pedir outra carta?(sim/nao)");
            resposta=teclado.next();


            while(resposta.equalsIgnoreCase("sim") && contarCartas(player.CartasNaMao)<21){
                player.ReceiveCard(this.DealCards(baralho));
                System.out.println("Suas cartas atuais: " + player.CartasNaMao);

                if(contarCartas(player.CartasNaMao)>21){
                    break;
                }

                System.out.println("Voce quer pedir outra carta? (sim/nao)");
                resposta=teclado.next();
            }
        }

        if(contarCartas(player.CartasNaMao)<=21 && contarCartas(cartasMesa)<17){
            System.out.println("Dealer está comprando");
            int soma= this.contarCartas(cartasMesa);
                    
            while(soma<17){
                this.viraCarta(baralho,cartasMesa);
                soma= this.contarCartas(cartasMesa);
            }
            System.out.println("Cartas finais na mesa: "+cartasMesa);
        }
        
        
    }

    //COMPARA QUEM VENCEU E TIRA OU SOMA VALOR NA CONTA DO PLAYER
    public String calculateBet(int aposta, Player player, ArrayList<Integer> cartasMesa){
        int pontosPlayer= this.contarCartas(player.CartasNaMao);
        int pontosDealer= this.contarCartas(cartasMesa);

        //CASO PLAYER-> RETORNAR STRINGS EM CADA CASO
        if(pontosPlayer>21){
            resultado="Perdeu (estourou)";
            System.out.println("Player perdeu de " + pontosPlayer + " a " + pontosDealer);
            System.out.println("Conta: "+ player.getConta());
            
            return resultado;
        }
        //CASO DEALER
        else if(pontosDealer>21){
            resultado ="Ganhou(Dealer estourou)";
            System.out.println("Player ganhou de " + pontosPlayer + " a " + pontosDealer);
            player.setConta(player.getConta()+ aposta*2);
            System.out.println("Conta: "+ player.getConta());
            return resultado;
           
        }
        else if(pontosPlayer>pontosDealer){
            if(pontosPlayer==21){
                resultado="BLACKJACK";
                System.out.println("BLACKJACK");
                player.setConta(player.getConta() +(int) (aposta*2.5));
                System.out.println("Conta: "+ player.getConta());
                return resultado;
            }else{
                resultado="ganhou";
                System.out.println("Player ganhou de " + pontosPlayer + " a " + pontosDealer);
                player.setConta(player.getConta()+ aposta*2);
                System.out.println("Conta: "+ player.getConta());
                return resultado;
            }
        }else if(pontosPlayer<pontosDealer){
            System.out.println("Player perdeu de " + pontosPlayer + " a " + pontosDealer );
            System.out.println("Conta: "+ player.getConta());
            player.setConta(player.getConta());
            resultado = "Perdeu";
            return resultado;
           
        }
        else{
            resultado = "Empate";
            player.setConta(player.getConta() + aposta);
            System.out.println("Empate");
            System.out.println("Conta: "+ player.getConta());
            return resultado;
        }
    }
    //Serve pra simular as partidas pra ficar + rápido
    public void simularPartida(ArrayList<Integer> baralho, Player player, ArrayList<Integer> cartasMesa){
         //1a rodada de dar cartas
        player.ReceiveCard(this.DealCards(baralho));

        //ADICIONA DIRETO NO ARRAYLIST DO DEALER
        cartasMesa.add(this.DealCards(baralho));

        //2a rodada de dar cartas
        player.ReceiveCard(this.DealCards(baralho));
        cartasMesa.add(this.DealCards(baralho));

        while(this.contarCartas(player.CartasNaMao)<16){
            player.ReceiveCard(this.DealCards(baralho));

            if(this.contarCartas(player.CartasNaMao)>21)
                break;
        }

        if(this.contarCartas(player.CartasNaMao)<=21){
            int somaMesa= this.contarCartas(cartasMesa);
            while(somaMesa<17){
                this.viraCarta(baralho, cartasMesa);
                somaMesa= this.contarCartas(cartasMesa);
            }
        }
    }
        
}