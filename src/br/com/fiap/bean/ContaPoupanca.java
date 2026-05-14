package br.com.fiap.bean;
//implements, funciona como a extends.
//Só que ao invés de puxar os metodos e atributos de uma classe, puxa os metodos da interface.
//O comentario a baixo é o javadoc, serve para fazer vários comentario
//esses comentarios aparecem em HTML e tem metodos de exibição especifico e também servem para comentar o que o código faz
/**
 * Classe serve para objetos do tipo Conta Poupança
 * @author DAcuébaço da siva pintoMole
 * @version 1.0.1
 * @since JDK 21
 */

public class ContaPoupanca implements ContaBancaria{
    //Criando os atributos
    private int numConta;
    private float saldo;

    //Implementando os construtores
    public ContaPoupanca() {}

    //Criando os metodos getters e setters
    public int getNumConta() {
        return numConta;
    }
    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }
    public float getSaldo() {
        return saldo;
    }
    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    //Criando metodos
    //metodos da classe para fazer a mensagem de errro desaparecer
    //Override é uma implementação de um metodo

    /**
     * Permite sacar um valor informado.
     * @param valor indica valor a ser sacado.
     * @return valor(float) do saldo atualizado.
     */
    public float sacar(float valor) {
        try {
            if (valor <= saldo) {
                saldo -= valor;
            } else {
                throw new Exception("Saldo insuficiente");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return saldo;
    }

    /**
     * Permite depositar um valor informado
     * @param valor indica valor a ser depositado
     * @return valor(float) do saldo atualizado
     */
    public float depositar(float valor) {
        saldo += valor;
        return saldo;
    }
}
