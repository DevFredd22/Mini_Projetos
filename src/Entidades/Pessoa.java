package Entidades;

import java.util.Scanner;

public class Pessoa extends Data {

	public Pessoa() {
	}
	
	public Pessoa(String data_Hora, String nome, int idade, String cpf, String cpf_Formatado, String[] genero,
			int id_genero, int indice_rendas, double total_Rendas, double credito, String tipo, double juros_Cartao,
			String juros, String jurosFormat, Scanner sc) {
		super(data_Hora);
		Nome = nome;
		Idade = idade;
		Cpf = cpf;
		Cpf_Formatado = cpf_Formatado;
		Genero = genero;
		this.id_genero = id_genero;
		this.indice_rendas = indice_rendas;
		Total_Rendas = total_Rendas;
		this.credito = credito;
		Tipo = tipo;
		this.juros_Cartao = juros_Cartao;
		Juros = juros;
		JurosFormat = jurosFormat;
		this.sc = sc;
	}

	public String Nome;
	public int Idade;
	public String Cpf;
	public String Cpf_Formatado;
	public String[] Genero = { "", "Masculino", "Feminino" };
	public int id_genero;
	public int indice_rendas;
	public double Total_Rendas;
	public double credito = 0.0;

	public String Tipo;
	public double juros_Cartao = 0.0;
	public String Juros;
	public String JurosFormat;

	Scanner sc = new Scanner(System.in);

	public void Formatar_Cpf(String cpf) {

		while (!cpf.matches("^[0-9]{11}$")) {
			System.out.println("Erro!\nCertifique-se que tem:\n\n*11 Digitos\n*Somente Numeros");
			cpf = sc.next();
		}
		Cpf_Formatado = String.format("%s.%s.%s.-%s", cpf.substring(0, 3), cpf.substring(3, 6), cpf.substring(6, 9),
				cpf.substring(9));

	}

	public void Rendas(int indice) {

		double[] renda = new double[indice];
		for (int limite = 0; limite < indice_rendas; limite++) {
			System.out.println("Digite o valor da renda (" + (limite + 1) + ")");
			renda[limite] = sc.nextDouble();

		}

		for (double total : renda) {
			Total_Rendas += total;
		}
	}

	public void Verificar_Idade() {

		if (Idade < 18) {

			System.out.println("Infelizmente voce não pode criar uma conta");
			System.exit(Idade);
		}

	}

	public void LevelConta() {

		double juros[] = new double[4];
		juros[0] = 0.0;
		juros[1] = 3.1;
		juros[2] = 8.4;
		juros[3] = 14.6;

		if (Idade > 17 && Total_Rendas > 2000) {
			Tipo = "Gold";
			juros_Cartao = juros[1];
			Juros = juros_Cartao + "%";

		}

		else if (Total_Rendas < 2000 && Total_Rendas > 1500) {

			Tipo = "Prata";
			juros_Cartao = juros[2];
			Juros = juros_Cartao + "%";
		}

		else if (Total_Rendas > 1000) {

			Tipo = "Bronze";
			juros_Cartao = juros[3];
			Juros = juros_Cartao + "%";

		}

		else {

			System.out.println("Infelizmente Nosso Banco Não Aceita Clientes com esse nivel de renda...");
			System.exit(0);
		}
	}

	public void Credito() {

		credito += Total_Rendas / 2;

	}

}