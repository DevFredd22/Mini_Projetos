package entidades;

import java.util.Scanner;

public class Servicos extends Produtos {

	Scanner sc = new Scanner(System.in);
	
	public void VerificarEstoque(int id, int quantidade) {
		
		while(quantidade>Quantidades[id]) {
		System.out.println("Quantidade Superior ao estoque atual:\nDigite um valor inferior a: ("+Quantidades[id]+")\n");
		quantidade = sc.nextInt();
			
		}
	}
	
	public void VerificarItem(int id) {
		while(id>6||id<1) {
		  	System.out.println("Id invalido");
				id = sc.nextInt();
			}
	}
	
    public void AtualizarValor(int id) {
    	Valor[id]=Quantidades[id]*PrecoUnitario[id];

    
    }
	
	public void RemoverProduto(int id, int quantidade) {
		VerificarEstoque(id, quantidade);
		Quantidades[id]+=-quantidade;
		AtualizarValor(id);
		
		
	}
	
	public void CalculoSubtotal(int id, int quantidade) {
		
		Subtotal = 0.0;
		Subtotal = PrecoUnitario[id]*quantidade;
		subtotal.add(Subtotal);
	}

	
	
}
