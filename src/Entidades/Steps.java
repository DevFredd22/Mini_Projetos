package Entidades;

import java.util.Scanner;

public class Steps extends Mensagens {

	Scanner sc = new Scanner(System.in);

	public void Start() {

		System.out.println(Msg_Saudacao);
		Id_Combustivel = sc.nextInt();

		while (Id_Combustivel < 1 || Id_Combustivel > 4) {  //Verificacao de Erro Tipo de Combustivel
			System.out.println(Msg_ErroSudacao);
			Id_Combustivel = sc.nextInt();

		}

		switch (Id_Combustivel) {

		case 1: {

			System.out.println(Msg_Pagamento);
			Pagamento = sc.nextDouble();

			System.out.println(Msg_Pagamento_2);
			Id_Pagamento = sc.nextInt();

			while (Id_Pagamento < 1 || Id_Pagamento > 4) {  //Verificacao de Erro Tipo de Combustivel
				System.out.println(Msg_ErroSudacao_2);
				Id_Pagamento = sc.nextInt();

			}

			if (Id_Pagamento == 3) {
				
				System.out.println(Msg_Parcelas);
				Parcelas = sc.nextInt();

				while (Parcelas < 1 || Parcelas > 12) {
					System.out.println(Msg_ErroParcelas);
					Parcelas = sc.nextInt();
				}
				 System.out.println(NotaFiscal_Credito());
			} else {
				System.out.println(NotaFiscal());


			}


			break;
		}

		case 2: {

			System.out.println(Msg_Pagamento);
			Pagamento = sc.nextDouble();

			System.out.println(Msg_Pagamento_2);
			Id_Pagamento = sc.nextInt();

			while (Id_Pagamento < 1 || Id_Pagamento > 4) {  //Verificacao de Erro Tipo de Combustivel
				System.out.println(Msg_ErroSudacao_2);
				Id_Pagamento = sc.nextInt();

			}

			if (Id_Pagamento == 3) {
				
				System.out.println(Msg_Parcelas);
				Parcelas = sc.nextInt();

				while (Parcelas < 1 || Parcelas > 12) {
					System.out.println(Msg_ErroParcelas);
					Parcelas = sc.nextInt();
				}
				 System.out.println(NotaFiscal_Credito());
			} else {
				System.out.println(NotaFiscal());


			}
			
			break;
		}

		case 3: {

			System.out.println(Msg_Pagamento);
			Pagamento = sc.nextDouble();

			System.out.println(Msg_Pagamento_2);
			Id_Pagamento = sc.nextInt();

			while (Id_Pagamento < 1 || Id_Pagamento > 4) {  //Verificacao de Erro Tipo de Combustivel
				System.out.println(Msg_ErroSudacao_2);
				Id_Pagamento = sc.nextInt();

			}

			if (Id_Pagamento == 3) {
				
				System.out.println(Msg_Parcelas);
				Parcelas = sc.nextInt();

				while (Parcelas < 1 || Parcelas > 12) {
					System.out.println(Msg_ErroParcelas);
					Parcelas = sc.nextInt();
				}
				 System.out.println(NotaFiscal_Credito());
			} else {
				System.out.println(NotaFiscal());


			}
			break;
		}

		case 4: {

			System.out.println(Msg_Pagamento);
			Pagamento = sc.nextDouble();

			System.out.println(Msg_Pagamento_2);
			Id_Pagamento = sc.nextInt();

			while (Id_Pagamento < 1 || Id_Pagamento > 4) {  //Verificacao de Erro Tipo de Combustivel
				System.out.println(Msg_ErroSudacao_2);
				Id_Pagamento = sc.nextInt();

			}

			if (Id_Pagamento == 3) {
				
				System.out.println(Msg_Parcelas);
				Parcelas = sc.nextInt();

				while (Parcelas < 1 || Parcelas > 12) {
					System.out.println(Msg_ErroParcelas);
					Parcelas = sc.nextInt();
				}
				 System.out.println(NotaFiscal_Credito());
			} else {
				System.out.println(NotaFiscal());


			}
			break;
		}

		default:
			System.out.println("Erro");
		}

	}

}
