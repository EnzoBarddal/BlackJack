historico= read.csv("Historico_BlackJack.csv", sep = ";")

Dados_Rodadas= read.csv("Cartas_BlackJack.csv", sep = ";")

#Ver a distribuição de vitorias, derrotas e empates
palavras_vitoria= c("ganhou", "Ganhou(Dealer estourou)", "BLACKJACK")
palavras_derrota= c("Perdeu", "perdeu", "Perdeu (estourou)")


vitorias= sum(historico$ Resultado%in% palavras_vitoria, na.rm=TRUE)
Derrotas=sum(historico$ Resultado%in% palavras_derrota, na.rm=TRUE)
empate=sum(historico$ Resultado=="Empate", na.rm=TRUE)

#Gráfico de vitorias/derrotas conforme o jogo avança

vit_acum=cumsum(grepl(palavras_vitoria, historico$Resultado, ignore.case = TRUE))
der_acum=cumsum(grepl(palavras_derrota, historico$Resultado, ignore.case = TRUE))
emp_acum=cumsum(grepl("empate|Empate", historico$Resultado, ignore.case = TRUE))

plot(historico$Rodada, vit_acum, type = "l", col="#918",lwd=2,xlim = c(1, max(historico$Rodada)), ylim=c(0, max(c(vit_acum, der_acum, emp_acum))),
     xlab="Rodada", ylab="Total de vezes", main=NULL)

lines(historico$Rodada, der_acum, col="#999", lwd=2)
lines(historico$Rodada, emp_acum, col="#157", lwd=2)

legend("topleft", 
       legend = c("Vitórias", "Derrotas", "Empates"), 
       col = c("#918", "#999", "#157"), 
       lwd = 2)



#Ver se tem probabilidade de vencer se tiver uma carta específica na mão

cartas=read.csv("Cartas_BlackJack.csv", sep = ";")
dados_completos=merge(historico,cartas,by="Rodada")



#Escolhe qual carta você quer verificar
carta_alvo= 10

#vai ver se ela aparece em algum momento de QUALQUER coluna do jogador
tem_carta=apply(colunas_player,1,function(linha){
  any(trimws(tolower(linha))== tolower(carta_alvo), na.rm=TRUE)
})

#Vai ver em quais rodadas essa carta apareceu
# 1. Usa a sua variável existente para identificar as vitórias
venceu <- trimws(tolower(historico$Resultado)) %in% trimws(tolower(palavras_vitoria))
print(sum(venceu))

colunas_player=dados_completos[,c("P_C1","P_C2","P_C3","P_C3","P_C4","P_C5","P_C6","P_C7")]
valores_unicos <- sort(unique(na.omit(unlist(colunas_player))))


#Calcula o ranking para cada valor numérico de carta
ranking <- sapply(valores_unicos, function(val) {
  tem <- apply(colunas_player, 1, function(linha) any(linha == val, na.rm = TRUE))
  mean(venceu[tem], na.rm = TRUE) * 100
})

#Nomeia, ordena e plota o gráfico colorido
names(ranking) <- paste("Carta", valores_unicos)
ranking_ordenado <- sort(ranking, decreasing = TRUE)

barplot(ranking_ordenado, 
        col = "steelblue", 
        ylim = c(0, 100),
        ylab = "Chance de Vitória (%)", 
        main = "Probabilidade de Vitória por Valor da Carta",
        las = 2)



