package Entidades;

import java.util.Scanner;
import java.util.Random;

public class Funcionario {

	Scanner sc = new Scanner(System.in);
    Random random = new Random();

	public String Nome;
	public int Id_Contrato = random.nextInt(100)+1;
	public String[] Cargo = { "Estagiario", "Vendedor", "Gerente" };

	public double[] Valor_Por_Hora = { 7.5, 10.0, 30.0 };
	public int[] Horas_Trabalhadas = { 80, 160, 160 };
	public double Vales;
	public double Salario = 0.0;

	public int escolha;

	public double Mensal(int indice) {

		Salario += Valor_Por_Hora[indice] * Horas_Trabalhadas[indice] - Vales;

		return Salario;
	}

	public String Descricao(int indice) {

		String Mensagem;

		Mensagem = String.format("Nome: %s\nContrato: %d\nCargo: %s\nHoras Trabalhadas: %d\nValor por Hora:"
				+ " %.2f$\nVales: %.2f\nSalario Final: %.2f$ ",Nome,Id_Contrato,Cargo[escolha],
				Horas_Trabalhadas[indice],Valor_Por_Hora[indice],Vales,Mensal(indice) );
		
		return Mensagem;

	}

	public void Steps() {

		System.out.println("Digite Seu Nome: ");
		Nome = sc.nextLine();

		System.out.println("Cargo:\n(1)Estagiario\n(2)Vendedor\n(3)Gerente");
		escolha = sc.nextInt();

		while (escolha > 3 || escolha < 1) {

			System.out.println("Erro!");
			escolha = sc.nextInt();
		}
		
		if (escolha == 1) {
			int indice = 0;

			System.out.println("Vales: ");
			Vales = sc.nextDouble();
			System.out.println(Descricao(indice));
		}

		else if (escolha == 2) {
			int indice = 1;
			System.out.println("Vales: ");
			Vales = sc.nextDouble();
			System.out.println(Descricao(indice));

		}

		else if (escolha == 3) {

			int indice = 2;
			System.out.println("Vales: ");
			Vales = sc.nextDouble();
			System.out.println(Descricao(indice));
		}

	}

}
