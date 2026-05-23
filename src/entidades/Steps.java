package entidades;

import java.util.Scanner;

public class Steps extends Servicos {

	Scanner sc = new Scanner(System.in);
	
	String mensagem="";
	String Mensagem="";
	
	public String Opcao_01() {
		
		int Id;
		int Itens;
		int Quantidade;
		String Mensagem_Opc_1="";
		
		System.out.println("São Quantos Itens?");
		 Itens = sc.nextInt();
		
		for(int limite = 1;limite<=Itens;limite++) {
			
			System.out.println("Digite o Id do Item #"+limite+"\n(1)Feijão\n(2)Arroz\n(3)Café\n(4)Açúcar\n(5)Leite Liquido\n(6)Leite em Pó");
			Id = sc.nextInt(); 
	    	VerificarItem(Id);
			
			System.out.println("Item: '"+Nomes[Id]+"' Digite a quantidade:");
			Quantidade = sc.nextInt();
			 
			RemoverProduto(Id, Quantidade);
			CalculoSubtotal(Id, Quantidade);
			
			if(limite==Itens) {	for(Double geral:subtotal) { Total+=geral; } }
			 Mensagem_Opc_1 +=String.format("| 0%d | %-15s | %-30s | %-10d | %-14.2f | %-8.2f |\n",Id,Nomes[Id],Descricoes[Id],Quantidade, PrecoUnitario[Id],subtotal.get(limite-1));

		}
	    Mensagem="";
		Mensagem="-------------------------------------<<<  RELATORIO DE COMPRA  >>>----------------------------------\n\n| ID | PRODUTO         | DESCRICAO                      | QUANTIDADE | PRECO UNITÁRIO | SUBTOTAL |\n\n"+Mensagem_Opc_1+"\nTotal: "+String.format("%.2f\n__________________________________________________________________________________________________\n", Total);
	
		subtotal.clear();
	    Total =0.0;
	    
	    return Mensagem;
	
	}
	
	public String Opcao_02() {
	
	int id;	
    System.out.println("DIGITE O ID DO ITEM:");
    id = sc.nextInt();

    VerificarItem(id);
    AtualizarValor(id);
    Mensagem =String.format("ITEM ENCONTRADO!\n\nINFORMAÇÃO DETALHADA:\n\nPRODUTO: %s\nDESCRICAO:%s\nQUANTIDADE:%d\nPRECO UNITÁRIO:%.2f\nVALOR EM ESTOQUE: %.2f \n", Nomes[id],Descricoes[id],Quantidades[id],PrecoUnitario[id],Valor[id]);
	
	return Mensagem;
	
	}
	
	public String Opcao_03() {
		
		System.out.println("INFORMAÇÃO DETALHADA DO ESTOQUE\n\n");

		for(int limite =1;limite<=6;limite++) {
        
		AtualizarValor(limite);
	    Mensagem+=String.format("PRODUTO:%s\nDESCRIÇÃO:%s\nQUANTIDADE:%d\nPREÇO UNITÁRIO:%.2f\nVALOR: %.2f\n\n",Nomes[limite],Descricoes[limite],Quantidades[limite],PrecoUnitario[limite],Valor[limite]);

		}

        for(Double geral:Valor) {Total+=geral;}

        mensagem=String.format("VALOR TOTAL EM ESTOQUE: %.2f\n\n",Total);
        Total=0.0;
        return Mensagem+mensagem;
	
	}
	
	public void Opcao_04() {
		
		System.out.println("Programa Encerrado...");
		System.exit(0);
	
	}
	
	public void Start() {
		
		int escolha;
		
		do {
		
		System.out.println("--------------SISTEMA DE MERCADO--------------\n\n(1)Comprar Item                              |\n(2)Buscar Item                               |\n(3)Ver Todos Itens                           |\n(4)Encerrar Programa                         |\n_____________________________________________\n");
		 escolha = sc.nextInt();
		
		while(escolha>4||escolha<1) {	System.out.println("Escolha uma das Opcões Acima:");escolha = sc.nextInt();}
		
		if(escolha==1) {  System.out.println(Opcao_01());}
		
		else if(escolha==2) {System.out.println(Opcao_02()); }
		
		else if(escolha==3) {System.out.println(Opcao_03()); }
		
		else { Opcao_04(); }
		
		System.out.println("Deseja Voltar ao menu Principal?\n(1)Sim\n(2)Não");
		escolha = sc.nextInt();
		
		}while(escolha!=2);
		
		System.out.println("Programa Encerrado");
		
	}
	
}
