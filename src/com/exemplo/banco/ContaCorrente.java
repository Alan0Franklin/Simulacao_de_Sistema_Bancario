package com.exemplo.banco;

public class ContaCorrente extends Conta implements ITributavel {
	public double taxa_extra = 0.05;
	
	public ContaCorrente(String nome_cliente) {
		super(nome_cliente);
		this.tipo_conta = "Corrente";
		resumoConta();
	}

	@Override
	public boolean sacar(double valor) {
		boolean resultado = false;
		if (0 >= valor){System.out.printf("  ├─> [Error]: Operação de sacar R$ %.2f da conta %d não autorizada. Valor negativo ou nulo.%n", valor, this.numero);}
		else if (this.saldo >= valor * (1 + taxa_extra)){
	        this.saldo -= valor * (1 + taxa_extra);
	    	System.out.printf("  ├─> R$ %.2f foram sacados da conta %d.%n", valor, this.numero);
	    	System.out.printf("  ├─> + R$ %.2f de taxa de 5%% sobre valor sacado de conta corrente.%n", valor * taxa_extra);
	    	resultado = true;
	    }
	    else if (this.saldo >= valor) {System.out.printf("  ├─> [Error]: Operação de sacar R$ %.2f da conta %d não autorizada. Saldo insuficiente para cobrir o valor do saque + a tarifa.%n", valor, this.numero);}
	    else {System.out.printf("  ├─> [Error]: Operação de sacar R$ %.2f da conta %d não autorizada. Saldo insuficiente para cobrir o valor do saque.%n", valor, this.numero);}
		return resultado;
	}
	
	@Override
	public boolean transferir(double valor, Conta conta_destino) {
		boolean resultado = false;
		if (0 >= valor){System.out.printf("  ├─> [Error]: Operação de transferir R$ %.2f da conta %d não autorizada. Valor negativo ou nulo.%n", valor, this.numero);}
		else if (this.saldo >= valor * (1 + taxa_extra)){
	        this.saldo -= valor * (1 + taxa_extra);
	        conta_destino.saldo += valor;
	    	System.out.printf("  ├─> R$ %.2f foram transferidos da conta %d para a conta %d.%n", valor, this.numero, conta_destino.getNumero());
	    	System.out.printf("  ├─> + R$ %.2f de taxa de 5%% sobre valor transferido de conta corrente.%n", valor * taxa_extra);
	    	resultado = true;
	    }
	    else if (this.saldo >= valor) {System.out.printf("  ├─> [Error]: Operação de transferir R$ %.2f da conta %d não autorizada. Saldo insuficiente para cobrir o valor da transferência + a tarifa.%n", valor, this.numero);}
	    else {System.out.printf("  ├─> [Error]: Operação de transferir R$ %.2f da conta %d não autorizada. Saldo insuficiente para cobrir o valor da transferência.%n", valor, this.numero);}
		return resultado;
	}
	
	@Override
	public double calculaTributos() {return this.saldo * 0.01;}
}