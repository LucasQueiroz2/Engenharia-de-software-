public class Prova {
    private int idProva;
    private String dataRealizacao;
    private double nota;

    public Prova(int idProva, String dataRealizacao, double nota) {
        this.idProva = idProva;
        this.dataRealizacao = dataRealizacao;
        this.nota = nota;
    }

    public void exibirProva() {
        System.out.println("Prova cadastrada na data: " + dataRealizacao);
    }
}