import pandas as pd;
import os;
import matplotlib.pyplot as plt;


df1= pd.read_csv("C:/FACULDADE/2-SEMESTRE/TEC. PROG/Historico_BlackJack.csv", sep=";")
#print(df1);

df2= df1[["Saldo Final", "Rodada"]].copy();

#Para continuar depois do 1000 e n recomeçar do 1
if(os.path.exists("SaldoXRodadas.csv") and os.path.getsize("SaldoXRodadas.csv")>0):
    historico= pd.read_csv("SaldoXRodadas.csv", sep=";")

    ultima_rodada= historico['Rodada'].max()
    ultimo_saldo= historico['Saldo Final'].iloc[-1]
else:
    historico=pd.DataFrame()
    ultima_rodada= 0
    ultimo_saldo= 0


df2['Rodada']=range(ultima_rodada+1,ultima_rodada+len(df2)+1)
df2['Saldo Final']=df2['Saldo Final']+ultimo_saldo

df_Junto=pd.concat([historico,df2], ignore_index=True)
df_Junto.to_csv("SaldoXRodadas.csv", sep=";", index=False)

df_Junto.plot(x='Rodada', y='Saldo Final', kind='line');

#regra_16= df2.iloc[:1000]
#regra_20= df2.iloc[1000:]

#plt.plot(regra_16['Rodada'], regra_16['Saldo Final'], label="Parar em 16 pontos")
#plt.plot(regra_20['Rodada'],regra_20['Saldo Final'], label="Parar em 20 pontos")


#plt.xlabel("Rodadas")
#plt.ylabel("Saldo Final")
#plt.title("Comparação entre estratégias");
#plt.legend()
#plt.grid(True)
plt.show()
