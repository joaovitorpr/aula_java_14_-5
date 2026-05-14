package br.com.fiap.bean;
//Usando o implementes para puxar os metodos da interface ContaBancaria
public class ContaEspecial implements ContaBancaria{
    //Criando os atributos
    private int numConta;
    private float saldo;
    private float limite;

    //Criando construtor
    public ContaEspecial() {}

    //Criando metodos getters and setters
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

    public float getLimite() {
        return limite;
    }

    public void setLimite(float limite) {
        this.limite = limite;
    }

    //Criando metodos

    /**
     * Permite sacar um valor informado.
     * @param valor informa o valor a ser sacado
     * @return return o novo valor de saldo
     */
    public float sacar(float valor) {
        try {
            if (valor <= (saldo + limite)) {
                float calculo = saldo + limite;
                calculo -= valor;
                saldo = calculo;
            } else {
                throw new Exception("ERRO: Valor de saque indisponivel");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return saldo;
    }

    /**
     * Permite depositar um informado.
     * @param valor informa o valor a ser depositado
     * @return retorna o novo valor do salo
     */
    public float depositar(float valor) {
        saldo += valor;
        return saldo;
    }
}
