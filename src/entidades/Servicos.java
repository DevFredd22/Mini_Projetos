package entidades;

import java.util.Scanner;

public class Servicos extends Conta_Padrao {
	
	Mensagem msg = new Mensagem();
	Scanner sc = new Scanner(System.in);
	int escolha;
	
	public void VerificarSenha() {
		
		while(getTentativa()!=getSenha()) {
			
			System.out.println(msg.Msg_1);
			escolha = sc.nextInt();
			setTentativa(escolha);
		}
		
		
	
	}
	
	public void Start() {
		
		System.out.println(msg.Msg_0);
		escolha = sc.nextInt();
		setTentativa(escolha);

		VerificarSenha();
		
		do {
		
		System.out.println(msg.Msg_2(getNome()));
		
		escolha = sc.nextInt();
		
		while(escolha>5|| escolha<1) {
			
			System.out.println(msg.Msg_3);
            escolha = sc.nextInt();

		}
		
		switch (escolha) {
		
		case 1: {
			System.out.println(msg.Msg_4(getSaldoAtual()));
			System.out.println(msg.Msg_10);
            escolha = sc.nextInt();
			
        break;		}
		
		
		
		case 2: {
			
			System.out.println(msg.Msg_5);
			double deposito = sc.nextDouble();
			AddSaldo(deposito);
			System.out.println(msg.Msg_10);
            escolha = sc.nextInt();
			
			
			
	        break;		}
		
		case 3: {

			System.out.println(msg.Msg_6);
			double saque = sc.nextDouble();
			RemSaldo(saque);
			System.out.println(msg.Msg_7(status));
			System.out.println(msg.Msg_10);
            escolha = sc.nextInt();
			
	        break;		}
		
		case 4: {
			System.out.println(msg.Msg_8(Credito));
			System.out.println(msg.Msg_10);
            escolha = sc.nextInt();
			
			
	        break;		}
		
		case 5: {
			
			System.out.println(msg.Msg_9);
	        break;		}
		
		default:
System.out.println("ERRO 456");		}

	}while(escolha ==1);
		
		
		
	}

}
