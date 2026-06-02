public class Professor {
    private int idProfessor;
    private String nome;
    private String especialidade;

    public Professor(int idProfessor, String nome, String especialidade) {
        this.idProfessor = idProfessor;
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public void exibirProfessor() {
        System.out.println("Professor: " + nome);
    }
}