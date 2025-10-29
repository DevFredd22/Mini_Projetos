package Entidades;

public class Cliente extends Produto {
	
	public Cliente(){}
	
	public Cliente(String data_Hora, String[] combustivel, double[] preco_Litro, int id_Combustivel,
			String[] forma_Pagamento, int id_Pagamento, double pagamento, double juros, int parcelas) {
		super(data_Hora, combustivel, preco_Litro, id_Combustivel);
		Forma_Pagamento = forma_Pagamento;
		Id_Pagamento = id_Pagamento;
		Pagamento = pagamento;
		Juros = juros;
		Parcelas = parcelas;
	}



	public String[] Forma_Pagamento = {"Vazio","Dinheiro","Pix","Credito","Debito"};
	public int Id_Pagamento;
	public double Pagamento;
	public double Juros =9.23;
	public int Parcelas;
	
	public double TotalEmLitros(double pago,double preco) {return pago/preco;}
	
	public double ValorComJuros() {return (Pagamento*Juros/100+Pagamento)/Parcelas;}


	
}
