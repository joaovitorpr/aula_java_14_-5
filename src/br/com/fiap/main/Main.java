package br.com.fiap.main;

import br.com.fiap.bean.ContaEspecial;
import br.com.fiap.bean.ContaPoupanca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int  numConta, opcao;
        float valor, saldo, limite;
        String escolha = "sim";
        Scanner scan;
        while (escolha.equalsIgnoreCase("sim")) {
            try {
                scan = new Scanner(System.in);
                System.out.println("Informe o seu tipo de conta bancaria\n1.Conta Poupança \n2.Conta Especial\n-");
                opcao = scan.nextInt();
                if (opcao == 1) {
                    System.out.println("Digite N° da conta e saldo");
                    numConta = scan.nextInt();
                    saldo = scan.nextFloat();
                    ContaPoupanca cp = new ContaPoupanca();
                    cp.setNumConta(numConta);
                    cp.setSaldo(saldo);
                    System.out.println("Escolha uma operação \n1.Sacar \n2.Depositar");
                    opcao = scan.nextInt();
                    switch (opcao){
                        case 1:
                            System.out.println("Digite o valor a ser sacado: ");
                            valor = scan.nextFloat();
                            System.out.printf("N° Conta: %d\nSaldo Atual: R$ %.2f \n", cp.getNumConta(), cp.sacar(valor));
                            break;
                        case 2:
                            System.out.println("Digite o vlor a ser depositado: ");
                            valor = scan.nextFloat();
                            System.out.printf("N° Conta: %d\nSaldo Atual: R$ %.2f \n", cp.getNumConta(), cp.depositar(valor));
                            break;
                        default:
                            System.out.println("Opção inválida");
                    }
                } else if (opcao == 2) {
                    System.out.println("Informe o número, saldo e limite da conta:");
                    numConta = scan.nextInt();
                    saldo = scan.nextFloat();
                    limite = scan.nextFloat();
                    ContaEspecial ce = new ContaEspecial();
                    ce.setNumConta(numConta);
                    ce.setSaldo(saldo);
                    ce.setLimite(limite);
                    System.out.println("Quais das opções deseja realizar?\n1.Sacar \n2.Depositar");
                    opcao = scan.nextInt();
                    switch (opcao){
                        case 1:
                            System.out.println("Informe o valor que deseja sacar:");
                            valor = scan.nextFloat();
                            System.out.printf("Número da conta: %d\nSaldo atual: %.2f", ce.getNumConta(), ce.sacar(valor));
                            break;
                        case 2:
                            System.out.println("Informe o valor que deseja depositar:");
                            valor = scan.nextFloat();
                            System.out.printf("Número da conta: %d\nSaldo atual: %.2f", ce.getNumConta(), ce.depositar(valor));
                            break;
                        default:
                            System.out.println("Opções inválidas!");
                    }
                } else {
                    throw new Exception("ERRO: Conta não entcontrada nas opções!");
                }
                System.out.println("\nDeseja continuar(sim|não)?");
                escolha = scan.next();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
