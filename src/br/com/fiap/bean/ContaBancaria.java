package br.com.fiap.bean;

public interface ContaBancaria {
    //A interface funciona para dizer quem é o metodo
    //Então se cria o(s) metodo(os) dentro dela
    public float sacar(float valor);
    public float depositar(float valor);
}
