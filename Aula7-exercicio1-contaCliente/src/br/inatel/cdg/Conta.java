package br.inatel.cdg;

public class Conta {

    private int numero;
    private float saldo;
    private float limite;
    private Cliente[] clientes = new Cliente[99];

    public Conta(){

        clientes = new Cliente[99];
    }

    public Cliente[] getClientes() {
        return clientes;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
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

    public void sacar(float quantia){
        if(quantia <= this.saldo && quantia <= this.limite){
            this.saldo -= quantia;
            System.out.println("Saque efetuado com sucesso! Seu novo saldo é: " + this.saldo);
        }
        else if(this.saldo > quantia){
            System.out.println("Erro! Saldo insuficiente! Saldo atual: " + this.saldo);
        } else if(quantia > limite){
            System.out.println("Erro! Valor requisitado maior que o limite de: " + this.limite);
        }
    }

    public void deposita(float quantia){
        if(quantia > 0){
            this.saldo += quantia;
            System.out.println("Valor depositado com sucesso! Novo valor: " + this.saldo);
        }
        else if(quantia <= 0){
            System.out.println("Erro! Valor inválido inserido.");
        }
    }

}
