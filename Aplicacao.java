public class Aplicacao {

    public static void main(String[] args) {

        Aluno aluno = new Aluno(
                1001,
                "Lucas",
                "111.111.111-11"
        );

        Professor professor = new Professor(
                1,
                "George Hamilton",
                "Engenharia de Software"
        );

        Disciplina disciplina = new Disciplina(
                10,
                "Engenharia de Software",
                80
        );

        Turma turma = new Turma(
                1,
                "2026.1",
                "19:00"
        );

        Prova prova = new Prova(
                1,
                "10/05/2026",
                9.5
        );

        aluno.exibirAluno();
        professor.exibirProfessor();
        disciplina.exibirDisciplina();
        turma.exibirTurma();
        prova.exibirProva();
    }
}