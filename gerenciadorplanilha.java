
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.ArrayList;

public class gerenciadorplanilha {
    public static void salvarRodada(int rodada, int aposta, int pontosPlayer, int pontosDealer, String resultado, int conta){
        try(FileWriter fw = new FileWriter("Historico_BlackJack.csv", true); PrintWriter pw=new PrintWriter(fw)){
            File arquivo = new File("Historico_BlackJack.csv");
            if(arquivo.length()==0){
                pw.println("Rodada;Aposta;Pontos Jogador;Pontos Mesa; Resultado;Saldo Final");
            }
            pw.println(rodada + ";" + aposta + ";" + pontosPlayer + ";" + pontosDealer + ";" + resultado + ";" + conta);
        } catch(IOException e){
            System.out.println("Erro ao salvar os dados no Excel" + e.getMessage());
        }
    }
    public static void SalvarCartasRodada(int rodada, ArrayList<Integer> CartasNaMao, ArrayList<Integer> cartasMesa){    
    String cartasPlayer = formatar(CartasNaMao, 7);
    String cartasDealer = formatar(cartasMesa, 7);

    try (FileWriter fw = new FileWriter("Cartas_BlackJack.csv", true); PrintWriter pw = new PrintWriter(fw)) {
        File arquivo = new File("Cartas_BlackJack.csv");
        if (arquivo.length() == 0) {
            pw.println("Rodada;P_C1;P_C2;P_C3;P_C4;P_C5;P_C6;P_C7;D_C1;D_C2;D_C3;D_C4;D_C5;D_C6;D_C7");
        }
        pw.println(rodada + ";" + cartasPlayer + ";" + cartasDealer);
    } catch (IOException e) {
        System.out.println("Erro ao salvar as cartas no Excel: " + e.getMessage());
    }
}


    private static String formatar(List<Integer> mao, int maxCartas){
        String colunas = "";
        for(int i=0;i< maxCartas;i++){
            if(i<mao.size())
                colunas += mao.get(i);
            if (i<maxCartas-1)
                colunas+=";";
            
        }
        return colunas;
    }
}

//DA PRA FAZER VARIAS ANALISES, EX: QUE TIPO DE RESULTADO MAIS OCORREU, VARIANCIA DO SALDO CONFORME AS RODADAS, PLACAR MÉDIO, ETC.