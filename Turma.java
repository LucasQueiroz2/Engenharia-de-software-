public class Turma {
    private int idTurma;
    private String periodo;
    private String horario;

    public Turma(int idTurma, String periodo, String horario) {
        this.idTurma = idTurma;
        this.periodo = periodo;
        this.horario = horario;
    }

    public void exibirTurma() {
        System.out.println("Turma: " + idTurma);
    }
}