package Entidades;

public class Produto extends Data {
	
	public Produto() {}
		
	public Produto(String data_Hora, String[] combustivel, double[] preco_Litro, int id_Combustivel) {
		super(data_Hora);
		Combustivel = combustivel;
		Preco_Litro = preco_Litro;
		Id_Combustivel = id_Combustivel;
	}

	public String [] Combustivel = {"Vazio","Gasolina","Diesel","Etanol","Nitrus"};
    public double [] Preco_Litro = {0.0, 5.66, 5.20, 4.88, 8.89};
    public int Id_Combustivel;
	
}
