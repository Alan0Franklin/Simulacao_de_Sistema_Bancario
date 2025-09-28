package com.exemplo.banco;

public class ContaPoupanca extends Conta {
	public ContaPoupanca(String nome_cliente) {
		super(nome_cliente);
		this.tipo_conta = "Poupança";
		resumoConta();
	}

	@Override
	public boolean sacar(double valor) {
		boolean resultado = false;
		if (0 >= valor){System.out.printf("  ├─> [Error]: Operação de sacar R$ %.2f da conta %d não autorizada. Valor negativo ou nulo.%n", valor, this.numero);}
		else if (this.saldo >= valor){
	        this.saldo -= valor;
	    	System.out.printf("  ├─> R$ %.2f foram sacados da conta %d.%n", valor, this.numero);
	    	resultado = true;
	    }
	    else {System.out.printf("  ├─> [Error]: Operação de sacar R$ %.2f da conta %d não autorizada. Saldo insuficiente para cobrir o valor do saque.%n", valor, this.numero);}
		return resultado;
	}

	@Override
	public boolean transferir(double valor, Conta conta_destino) {
		boolean resultado = false;
		if (0 >= valor){System.out.printf("  ├─> [Error]: Operação de transferir R$ %.2f da conta %d não autorizada. Valor negativo ou nulo.%n", valor, this.numero);}
		else if (this.saldo >= valor){
	        this.saldo -= valor;
	        conta_destino.saldo += valor;
	    	System.out.printf("  ├─> R$ %.2f foram transferidos da conta %d para a conta %d.%n", valor, this.numero, conta_destino.getNumero());
	    	resultado = true;
	    }
	    else {System.out.printf("  ├─> [Error]: Operação de transferir R$ %.2f da conta %d não autorizada. Saldo insuficiente para cobrir o valor da transferência.%n", valor, this.numero);}
		return resultado;
	}
}