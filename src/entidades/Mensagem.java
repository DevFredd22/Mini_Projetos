package entidades;

import entidades.enums.Status;

public class Mensagem {
	
	public Mensagem() {}
	
	public String Msg_0 = "BANCO SPLETT\n_______________________\n\nDigite sua Senha de Acesso";

	public String Msg_1 = "Erro! Senha Invalida, Tente Novamente\nSenha: ";
    
	public String Msg_2(String nome) {return "Seja Bem vindo "+ nome+" O que voce deseja Fazer?\n\n(1)Verificar Saldo\n(2)Depositar\n(3)Sacar\n(4)Consultar Credito\n(5)Encerrar Programa\n";}
    
	public String Msg_3 = "Erro!Escolha uma das opções acima.";

    public String Msg_4 (double saldo) { return String.format("O Seu Saldo Atual é de: %.2f", saldo);}

    public String Msg_5 ="Digite o Valor do Deposito: ";
   
    public String Msg_5_Erro (Status st) {   return"SITUAÇÃO: "+st+"\nVoce Ultrapassou o limite Maximo Permitido"; }
   
    public String Msg_6 = "Digite o valor do Saque";
  
    public String Msg_7(Status st) { return "Situação: "+st+"\n Retire o valor Solicitado";}
    
    public String Msg_8(double credito) { return String.format("Seu Limite de credito é de:%.2f ", credito); }

    public String Msg_9 = "Programa encerrado";
    
    public String Msg_10 = "Deseja Voltar ao menu Principal?\n(1)Sim\n(2)Não";

}
