public class Disciplina {
    private int idDisciplina;
    private String nome;
    private int cargaHoraria;

    public Disciplina(int idDisciplina, String nome, int cargaHoraria) {
        this.idDisciplina = idDisciplina;
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
    }

    public void exibirDisciplina() {
        System.out.println("Disciplina: " + nome);
    }
}