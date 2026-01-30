package Entidades;

import java.util.Scanner;

public class Mensagem extends Pessoa  {
	
	public Mensagem() {}	

	public Mensagem(String data_Hora, String nome, int idade, String cpf, String cpf_Formatado, String[] genero,
			int id_genero, int indice_rendas, double total_Rendas, double credito, String tipo, double juros_Cartao,
			String juros, String jurosFormat, Scanner sc, String a000_Saudacao, String a001_Erro_Nome,
			String a002_Msg_Cpf, String a003_Erro_Cpf, String a004_Msg_Idade, String a004_Erro_Idade,
			String a004_Msg_Genero, String a005_Erro_Genero, String a006_Msg_Rendas) {
		super(data_Hora, nome, idade, cpf, cpf_Formatado, genero, id_genero, indice_rendas, total_Rendas, credito, tipo,
				juros_Cartao, juros, jurosFormat, sc);
		A000_Saudacao = a000_Saudacao;
		A001_Erro_Nome = a001_Erro_Nome;
		A002_Msg_Cpf = a002_Msg_Cpf;
		A003_Erro_Cpf = a003_Erro_Cpf;
		A004_Msg_Idade = a004_Msg_Idade;
		A004_Erro_Idade = a004_Erro_Idade;
		A004_Msg_Genero = a004_Msg_Genero;
		A005_Erro_Genero = a005_Erro_Genero;
		A006_Msg_Rendas = a006_Msg_Rendas;
	}

	public String A000_Saudacao = "CADASTRO\n______________\nDigite Seu Nome Completo: ";
	public String A001_Erro_Nome ="Erro\nO Nome é composto por letras... ";
	public String A002_Msg_Cpf = "Digite seu Cpf";
	public String A003_Erro_Cpf = "Erro!\nCertifique-se que tem\n*11 Digitos\n*Somente Numeros";
	public String A004_Msg_Idade = "Qual a sua idade?";
	public String A004_Erro_Idade="Infelizmente para criar conta nesse banco é necessário ter mais de 17 anos...Sinto Muito";
	public String A004_Msg_Genero = "Qual Seu Genero?\n(1)Masculino\n(2)Feminino";
	public String A005_Erro_Genero = "Erro!\nEscolha uma das Opções Abaixo\n(1)Masculino\n(2)Feminino";
	public String A006_Msg_Rendas = "Quantas rendas voce Possui?";
	
    public String A008_Final() {	
    	return String.format("CADASTRO REALIZADO COM SUCESSO\n____________________________\nNome: %s\nIdade: %d\nCpf: %s\nGenero: %s\nNumero de rendas: %d\nTotal: %.2f$\nTipo de Conta: %s \nLimite de credito Inicial: %.2f\nJuros: %s \nData de Cadastro: %s", Nome,Idade,Cpf_Formatado,Genero[id_genero],indice_rendas,Total_Rendas,Tipo,credito,Juros,Data_Hora);
    }




}
