package com.exemplo.banco;

public abstract class Conta {
    private static int nextnum = 101;
	protected int numero;
	protected String nome_cliente;
	protected double saldo = 0.0;
	protected String tipo_conta;

	public Conta(String nome_cliente) {
		this.nome_cliente = nome_cliente;
		this.numero = nextnum;
		nextnum++;
	}
	
	public int getNumero() {return numero;}
	public String getNome_cliente() {return nome_cliente;}
	public double getSaldo() {return saldo;}
	public String getTipo_conta() {return tipo_conta;}

	public boolean depositar(double valor) {
		boolean resultado = !(0 >= valor);
		if (resultado) {
	        this.saldo += valor;
	    	System.out.printf("  ├─> R$ %.2f foram depositados na conta %d.%n", valor, this.numero);
	    }
	    else {System.out.printf("  ├─> Error: Operação de depósito de R$ %.2f na conta %d não autorizada. Motivo: Valor negativo ou nulo.%n", valor, this.numero);}
		return resultado;
	}

	public void resumoConta() {
		System.out.println("  |");
		System.out.printf("  ├─> Conta %s %d%n", this.tipo_conta, this.numero);
		System.out.println("  |   | ===");
		System.out.println("  |   | # Nome do Cliente: " + this.nome_cliente);
		System.out.println("  |   | ---" );
		System.out.printf("  |   | + Saldo: R$ %.2f%n", this.saldo);
		System.out.println("  |   ' " );
	}
	
	public abstract boolean sacar(double valor);
	public abstract boolean transferir(double valor, Conta conta_destino);
}