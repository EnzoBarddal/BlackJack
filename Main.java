import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        int resposta;
        Scanner teclado= new Scanner(System.in);
        System.out.println("O que voce quer jogar?\n 1.BlackJack(21)\n2.Simular partidas\n-1.Sair do Cassino\n");
        resposta=teclado.nextInt();

        Player player = new Player();

        int contadorRodada=1;

        
        while(resposta==1){

            System.out.println("Iniciando o BLACKJACK");

            player.CartasNaMao.clear();
            Baralho BaralhoBJ= new Baralho();
            Dealer dealer= new Dealer();
                

            player.Aposta(teclado);
            ArrayList<Integer> cartasMesa= new ArrayList<>();
            dealer.entregarCartasIniciais(BaralhoBJ.cartas, player, cartasMesa, teclado);


            int pontosP= dealer.contarCartas(player.CartasNaMao);
            int pontosD= dealer.contarCartas(cartasMesa);
            String resultadoRodada= dealer.calculateBet(player.aposta, player, cartasMesa);

            int saldoAtual= player.getConta();
            

            gerenciadorplanilha.salvarRodada(contadorRodada, player.aposta, pontosP, pontosD,
                 resultadoRodada, saldoAtual);

            gerenciadorplanilha.SalvarCartasRodada(contadorRodada, player.CartasNaMao, cartasMesa);

            System.out.println("Outra rodada? (1->sim/2->nao)");
            resposta=teclado.nextInt();
            contadorRodada++; 
        }

        if(resposta==2){
            int totalSimulacoes=1000;
            int apostaMedia= 250;

            for(int contador=1;contador<=totalSimulacoes;contador++){
                
                player.CartasNaMao.clear();

                if(apostaMedia<0){
                    player.setConta(player.getConta()+500);
                }

                player.setConta(player.getConta()-apostaMedia);

                Baralho BaralhoBJ= new Baralho();
                Dealer dealer= new Dealer();
                ArrayList<Integer> cartasMesa= new ArrayList<>();

                dealer.simularPartida(BaralhoBJ.cartas, player, cartasMesa);

                String resultado = dealer.calculateBet(apostaMedia, player, cartasMesa);

                int pontosP= dealer.contarCartas(player.CartasNaMao);
                int pontosD= dealer.contarCartas(cartasMesa);
                int saldoAtual= player.getConta();

            
                
                gerenciadorplanilha.salvarRodada(contador, apostaMedia, pontosP, pontosD, resultado, saldoAtual);
                gerenciadorplanilha.SalvarCartasRodada(contadorRodada, player.CartasNaMao, cartasMesa);
                System.out.println("Simulacao finalizada");

            }

        }
        if(resposta!=1 && resposta!=3){
            System.out.println("Saindo do Cassino");
        }

        teclado.close();

    }
}
