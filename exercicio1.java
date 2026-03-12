package main;

class Pessoa {
    private String nome;
    private Pessoa amigo;

    public Pessoa(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }
    public void setAmigo(Pessoa amigo) {
        this.amigo = amigo;
    }

    public Pessoa getAmigo() {
        return amigo;
    }

}

public class exercicio1 {
    public static void main(String[] args) {

        Pessoa p1 = new Pessoa("Inácio");
        Pessoa p2 = new Pessoa("Pedro");

        p1.setAmigo(p2);

        System.out.println(p1.getNome() + " é amigo de " + p1.getAmigo().getNome());
    }
}

