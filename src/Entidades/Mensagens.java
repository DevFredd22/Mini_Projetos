package Entidades;

public class Mensagens extends Cliente {
	
	public Mensagens() {}
	
	public Mensagens(String data_Hora, String[] combustivel, double[] preco_Litro, int id_Combustivel,
			String[] forma_Pagamento, int id_Pagamento, double pagamento, double juros, int parcelas,
			String msg_Saudacao, String msg_ErroSudacao, String msg_ErroSudacao_2, String msg_Pagamento,
			String msg_Pagamento_2, String msg_Parcelas, String msg_ErroParcelas) {
		super(data_Hora, combustivel, preco_Litro, id_Combustivel, forma_Pagamento, id_Pagamento, pagamento, juros,
				parcelas);
		Msg_Saudacao = msg_Saudacao;
		Msg_ErroSudacao = msg_ErroSudacao;
		Msg_ErroSudacao_2 = msg_ErroSudacao_2;
		Msg_Pagamento = msg_Pagamento;
		Msg_Pagamento_2 = msg_Pagamento_2;
		Msg_Parcelas = msg_Parcelas;
		Msg_ErroParcelas = msg_ErroParcelas;
	}



	public String Msg_Saudacao = "POSTO BUST BUY  VS 1.9\n\nSelecione O Tipo de Combustivel:\n\n(1)Gasolina\n(2)Diesel\n(3)Etanol\n(4)Nitrus";
	public String Msg_ErroSudacao ="ERRO!Escolha uma das Opções Acima...\n(1)Gasolina\n(2)Diesel\n(3)Etanol\n(4)Nitrus";
	public String Msg_ErroSudacao_2 ="ERRO!Escolha uma das Opções Acima...\n(1)Dinheiro\n(2)Pix\n(3)Credito\n(4)Debito";
	public String Msg_Pagamento = "Qual o Valor?";
    public String Msg_Pagamento_2 = "Qual a Forma de Pagamento?\n(1)Dinheiro\n(2)Pix\n(3)Credito\n(4)Debito";
    public String Msg_Parcelas = "Quantas Parcelas?";	
    public String Msg_ErroParcelas = "Erro O Indice de Parcelas é de 1-12\nParcelas: ";

public String NotaFiscal() {
	
	return"NOTA FISCAL\n___________________\n\n"
			
			+ "Tipo De Combustivel: "+Combustivel[Id_Combustivel]
			+ String.format("\nValor Por Litro: %.2f ",Preco_Litro[Id_Combustivel])
			+ String.format("\nValor Pago: %.2f",Pagamento)
			+ String.format("\nTotal Em Litros: %.2f",TotalEmLitros(Pagamento, Preco_Litro[Id_Combustivel]))
			+ "\nForma de Pagamento: "+Forma_Pagamento[Id_Pagamento]
            +"\nData: "+Data_Hora;
}


public String NotaFiscal_Credito() {
	
	return"NOTA FISCAL\n___________________\n\n"
			
			+ "Tipo De Combustivel: "+Combustivel[Id_Combustivel]
			+ String.format("\nValor Por Litro: %.2f ",Preco_Litro[Id_Combustivel])
			+ String.format("\nValor Pago: %.2f",Pagamento)
			+ String.format("\nTotal Em Litros: %.2f",TotalEmLitros(Pagamento, Preco_Litro[Id_Combustivel]))
			+ "\nForma de Pagamento: "+Forma_Pagamento[Id_Pagamento]
            + "\nNumero De Parcelas: "+Parcelas
	        + String.format("\nJuros: %.2f",Juros)
	        +"%"
	        + String.format("\nValor Por Parcela: %.2f",ValorComJuros())
	        +"\nData: "+Data_Hora;
}

 

} 


