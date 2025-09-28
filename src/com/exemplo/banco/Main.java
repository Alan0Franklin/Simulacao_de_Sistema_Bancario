package com.exemplo.banco;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    private static Conta buscar_conta(int numero_conta, ArrayList<Conta> lista_contas) {
		for (Conta c : lista_contas) {if (c.getNumero() == numero_conta) {return c;}}
		return null;
    }
	
	public static void main(String[] args) {
		try (Scanner cin = new Scanner(System.in)){
			int operacao;
			ArrayList<Conta> lista_contas = new ArrayList<Conta>();
			do {System.out.println("> Selecione uma operação: ");
				System.out.println("  | 1 - Criar Conta");
				System.out.println("  | 2 - Realizar Depósito");
				System.out.println("  | 3 - Realizar Saque");
				System.out.println("  | 4 - Realizar Transferência");
				System.out.println("  | 5 - Listar Contas");
				System.out.println("  | 6 - Calcular Total de Tributos");
				System.out.println("  | 7 - Sair");
				System.out.print("  !:> ");
				operacao = cin.nextInt();
				cin.nextLine();
				System.out.println("  | ===");
				String resultado_operacao = "Não_";
				switch(operacao) {
					case 1: // Criar Conta
						System.out.print("  !:> Informe o nome do cliente: ");
						String cliente = cin.nextLine();
						System.out.println("  |");
						System.out.println("  !:> Informe o tipo de conta a ser criada: ");
						System.out.println("  |   | 1 - Corrente");
						System.out.println("  |   | 2 - Poupança");
						System.out.print("  |   !:> ");
						int tipo_conta = cin.nextInt();
						cin.nextLine();
						if (tipo_conta == 1) {
							lista_contas.add(new ContaCorrente(cliente));
							resultado_operacao = "Corrente_";
						}
						else if (tipo_conta == 2) {
							lista_contas.add(new ContaPoupanca(cliente));
							resultado_operacao = "Poupança_";
						}
						else {
							System.out.println("  |   ├─> [Error]: Número de tipo de conta inválido.");
							System.out.println("  |   ' " );
						}
						System.out.println("  └─>_Operação_de_Criação_de_Conta_" + resultado_operacao + "Concluída_<\n");
						lista_contas.sort(Comparator.comparing((Conta c) -> c.getNumero()));
						break;
					case 2: // Realizar Depósito
						System.out.print("  !:> Informe o Número da Conta que deseja realizar o Depósito: ");
						int numero_conta_deposito = cin.nextInt();
						Conta conta_deposito = buscar_conta(numero_conta_deposito, lista_contas);
						if (conta_deposito != null) {
							System.out.print("  !:> Informe o Valor que deseja Depositar o dinheiro: ");
							double valor_deposito = cin.nextDouble();
							if (conta_deposito.depositar(valor_deposito)) {resultado_operacao = "";}
						}
						else {System.out.println("  ├─> [Error]: Conta " + numero_conta_deposito + " não encontrada.");}
						System.out.println("  └─>_Operação_de_Depósito_de_Conta_" + resultado_operacao + "Concluída_<\n");
						cin.nextLine();
						break;
					case 3: // Realizar Saque
						System.out.print("  !:> Informe o Número da Conta que deseja Sacar o dinheiro: ");
						int numero_conta_saque = cin.nextInt();
						Conta conta_saque =  buscar_conta(numero_conta_saque, lista_contas);
						if (conta_saque != null) {
							System.out.print("  !:> Informe o Valor que deseja ser Sacado: ");
							double valor_saque = cin.nextDouble();
							if (conta_saque.sacar(valor_saque)) {resultado_operacao = "";}
						}
						else {System.out.println("  ├─> [Error]: Conta de número " + numero_conta_saque + " não encontrada.");}
						System.out.println("  └─>_Operação_de_Saque_de_Conta_" + resultado_operacao + "Concluída_<\n");
						cin.nextLine();
						break;
					case 4: // Realizar Transferência
						System.out.print("  !:> Informe o Número da Conta que deseja Transferir o dinheiro: ");
						int numero_conta_transferencia = cin.nextInt();
						Conta conta_transferencia =  buscar_conta(numero_conta_transferencia, lista_contas);
						if (conta_transferencia != null) {
							System.out.print("  !:> Informe o Número da Conta a qual a Transferência é Destinada: ");
							int numero_conta_destino = cin.nextInt();
							if (numero_conta_destino == numero_conta_transferencia) {System.out.println("  ├─> [Error]: Conta de número " + numero_conta_destino + " já inserida.");}
							else {
								Conta conta_destino =  buscar_conta(numero_conta_destino, lista_contas);
								if (conta_destino != null) {
									System.out.print("  !:> Informe o Valor que deseja ser Transferido: ");
									double valor_transferencia = cin.nextDouble();
									if (conta_transferencia.transferir(valor_transferencia, conta_destino)) {resultado_operacao = "";}
								}
								else {System.out.println("  ├─> [Error]: Conta de número " + numero_conta_destino + " não encontrada.");}
							}
						}
						else {System.out.println("  ├─> [Error]: Conta de número " + numero_conta_transferencia + " não encontrada.");}
						System.out.println("  └─>_Operação_de_Transferência_de_Contas_" + resultado_operacao + "Concluída_<\n");
						cin.nextLine();
						break;
					case 5: // Listar Contas
						System.out.println("  ├─> Lista de Contas:");
						System.out.println("  | ===");
						for (Conta c : lista_contas) {c.resumoConta();}
						System.out.println("  └─>_Operação_de_Listagem_de_Contas_Concluída_<\n");
						break;
					case 6: // Calcular Total de Tributos
						System.out.println("  ├─> Cálculo de Tributos:");
						System.out.println("  | ===");
						double total_tributos = 0;
						for (Conta c : lista_contas) {
							if (c instanceof ITributavel conta_tributavel) {
								System.out.printf("  ├─> Conta %s %d%n", c.getTipo_conta(), c.getNumero());
								System.out.println("  |   | ---");
								double conta_tributo = conta_tributavel.calculaTributos();
								System.out.printf("  |   | + Tributo da Conta: R$ %.2f%n", conta_tributo);
								System.out.println("  |   | ===");
								System.out.println("  |   ' " );
								total_tributos += conta_tributo;
				            }
						}
						System.out.printf("  ├─> Total de Tributos: R$ %.2f%n", total_tributos);
						System.out.println("  └─>_Operação_de_Cálculo_Total_de_Tributos_Concluída_<\n");
						break;
					case 7: // Sair
						break;
					default:
						System.out.println("  └─> [Error]: Número de operação inválido.\n");
				}
			} while (operacao != 7);
			System.out.print("  └─>_Operação_de_Fim_de_Execução_do_Programa_Concluída_<");
			cin.close();
		}
	}
}