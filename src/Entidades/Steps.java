package Entidades;

public class Steps extends Mensagem {
	
	
	public void Start() {
		
		System.out.println(A000_Saudacao);
        Nome = sc.nextLine();
        
        System.out.println(A004_Msg_Idade);
        Idade = sc.nextInt();
        Verificar_Idade();
        
        System.out.println(A002_Msg_Cpf);
        Cpf = sc.next();
        
        Formatar_Cpf(Cpf);
        
        System.out.println(A004_Msg_Genero);
        id_genero = sc.nextInt();

        while(id_genero!=1&&id_genero!=2) {
        	
        	System.out.println(A005_Erro_Genero);
        	id_genero = sc.nextInt();    	
        
        }
        	
        System.out.println(A006_Msg_Rendas);
        indice_rendas = sc.nextInt();
        
        Rendas(indice_rendas);
        LevelConta();
        Credito();
        
        System.out.println(A008_Final());
      	
   	 
        
	

	}
	

}
