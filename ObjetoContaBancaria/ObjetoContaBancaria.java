package encapsulamento.ObjetoContaBancaria;

import java.util.Scanner;

import encapsulamento.ContaBancaria.ContaBancaria;

public class ObjetoContaBancaria {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		// Solicita o saldo inicial
		System.out.print("Informe o saldo inicial da conta: ");
		double saldoInicial = scanner.nextDouble();

		ContaBancaria conta = new ContaBancaria(saldoInicial);

		// Mostra saldo inicial
		System.out.println("Saldo inicial: " + conta.getSaldo());

		// Depósito 1
		System.out.print("Informe o valor do primeiro depósito: ");
		double deposito1 = scanner.nextDouble();
		conta.depositar(deposito1);

		// Depósito 2
		System.out.print("Informe o valor do segundo depósito: ");
		double deposito2 = scanner.nextDouble();
		conta.depositar(deposito2);

		// Mostra saldo após depósitos
		System.out.println("Saldo após depósitos: " + conta.getSaldo());

		// Saque
		System.out.print("Informe o valor do saque: ");
		double saque = scanner.nextDouble();
		conta.sacar(saque);

		// Mostra saldo final
		System.out.println("Saldo após saque: " + conta.getSaldo());

		scanner.close();
	}
}
