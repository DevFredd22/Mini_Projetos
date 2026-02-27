package entidades;

import entidades.enums.Status;

public class Conta_Padrao {

	public Conta_Padrao() {
	}

	private String Nome = "Frederico Albuquerque";
	private int Id_Conta = 2022131232;
	private int Senha = 202020;
	private int Tentativa;

	public static final double SaldoInicial = 0.0;
	private double SaldoAtual;
	private double Valor;
	public static final double [] TaxaSaque = { 0.0,5.0};

	public double [] LimiteConta = {0.0,1000};
	public double Credito = 0;
	
	public Status status;
	
	
	public String getNome() {
		return Nome;
	}

	public void setNome(String nome) {
		Nome = nome;
	}

	public int getId_Conta() {
		return Id_Conta;
	}

	public void setId_Conta(int id_Conta) {
		Id_Conta = id_Conta;
	}

	public int getSenha() {
		return Senha;
	}

	public void setSenha(int senha) {
		Senha = senha;
	}

	public int getTentativa() {
		return Tentativa;
	}

	public void setTentativa(int tentativa) {
		Tentativa = tentativa;
	}

	public double getSaldoAtual() {
		return SaldoAtual;
	}

	public void setSaldoAtual(double saldoAtual) {
		SaldoAtual = saldoAtual;
	}

	public double getValor() {
		return Valor;
	}

	public void setValor(double valor) {
		Valor = valor;
	}

	
	public void AddSaldo(double deposito) {

		if(getSaldoAtual()>=LimiteConta[1]) {
		
		status =Status.BLOQUEIO;
		System.out.println("Situação:"+status+"\nVoce Ultrapassou o limite Maximo Permitido");
		System.exit(Id_Conta);
		
		}
		
		SaldoAtual += SaldoInicial + deposito;
	}

	
	public void RemSaldo(double saque) {

		if(getSaldoAtual()<(saque+TaxaSaque[1])) {

			status =Status.RECUSADO;
     		System.out.println(status+"\nSaldo Insuficiente...");
			System.exit(Id_Conta);
	
		}
		
		else {
		
			status = Status.AUTORIZADO;
		    SaldoAtual += SaldoInicial - (saque + TaxaSaque[1]);
		   
		
		}
		
	}

	public String Consulta() {

		return String.format("O Saldo atual da conta é: %.2f ", getSaldoAtual());	
} 
	
	public void Limite_Credito() {
    Credito+=getSaldoAtual()/2;
	
	}
}
