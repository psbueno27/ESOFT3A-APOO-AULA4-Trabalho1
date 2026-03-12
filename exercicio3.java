package main;

import java.util.ArrayList;

class Funcionario {
    String nome;

    public Funcionario(String nome) {
        this.nome = nome;
    }
}

class Empresa {
    String nome;
    ArrayList<Funcionario> funcionarios = new ArrayList<>();

    public Empresa(String nome) {
        this.nome = nome;
    }

    public void adicionarFuncionario(Funcionario f) {
        funcionarios.add(f);
    }

    public void listarFuncionarios() {
        System.out.println("Funcionários da empresa " + nome + ":");

        for (Funcionario f : funcionarios) {
            System.out.println(f.nome);
        }
    }
}

public class exercicio3 {
    public static void main(String[] args) {

        Empresa emp = new Empresa("Tech Solutions");

        Funcionario f1 = new Funcionario("Ana");
        Funcionario f2 = new Funcionario("Lucas");

        emp.adicionarFuncionario(f1);
        emp.adicionarFuncionario(f2);

        emp.listarFuncionarios();
    }
}