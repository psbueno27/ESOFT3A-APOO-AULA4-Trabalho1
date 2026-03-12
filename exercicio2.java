package main;

class Estudante {
    String nome;

    public Estudante(String nome) {
        this.nome = nome;
    }
}

class Professor {
    String nome;

    public Professor(String nome) {
        this.nome = nome;
    }
}

class Disciplina {
    String nome;

    public Disciplina(String nome) {
        this.nome = nome;
    }
}

class Aula {
    Estudante estudante;
    Professor professor;
    Disciplina disciplina;

    public Aula(Estudante estudante, Professor professor, Disciplina disciplina) {
        this.estudante = estudante;
        this.professor = professor;
        this.disciplina = disciplina;
    }

    public void mostrarInfo() {
        System.out.println(estudante.nome + " estuda " + disciplina.nome +
                " com o professor " + professor.nome);
    }
}

public class exercicio2 {
    public static void main(String[] args) {

        Estudante e = new Estudante("Pedro");
        Professor p = new Professor("Flores");
        Disciplina d = new Disciplina("APOO");

        Aula aula = new Aula(e, p, d);
        aula.mostrarInfo();
    }
}
