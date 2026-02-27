package programas;

import java.util.Scanner;

import entidades.Conta_Padrao;

public class beta {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int escolha;
		Conta_Padrao conta = new Conta_Padrao();
		
		do {

			System.out.println("(1)Deposito\n(2)Saque\n(3)Saldo");
			escolha = sc.nextInt();
			
			if(escolha==1) {
			
			System.out.println("Digite o valor do deposito: ");
			double deposito = sc.nextDouble();
			conta.setValor(deposito);
			conta.AddSaldo(conta.getValor());

		
			}
			
			else if(escolha==2) {
				
				System.out.println("Digite o valor do saque: ");
				double saque = sc.nextDouble();
				
				conta.setValor(saque);
				conta.RemSaldo(conta.getValor());

				
			}
			
			else  {

				
System.out.println(conta.Consulta());

			}
			
			System.out.println("Deseja realizar outro deposito?\n(1)Sim\n(2)Não");
			escolha = sc.nextInt();
		
		} while (escolha == 1);

	}
}
