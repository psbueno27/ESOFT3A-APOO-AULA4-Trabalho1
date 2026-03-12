package main;

class Cliente {
    private String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}

class ContaBancaria {
    private int numero;
    private Cliente cliente;

    public ContaBancaria(int numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
    }

    public void mostrarDados() {
        System.out.println("Conta: " + numero);
        System.out.println("Cliente: " + cliente.getNome());
    }
}

public class exercicio4 {
    public static void main(String[] args) {

        Cliente c = new Cliente("Pedro");

        ContaBancaria conta = new ContaBancaria(1234, c);

        conta.mostrarDados();
    }
}