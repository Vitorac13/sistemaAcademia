package academia;

public class Academia {

    private final Aluno[] alunos = new Aluno[10];
    private final Professor[] professores = new Professor[5];
    private final Exercicio[] exercicios = new Exercicio[30];
    private int quantidadeAlunos;
    private int quantidadeProfessores;
    private int quantidadeExercicios;

    public boolean adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            return false;
        }
        if (quantidadeAlunos >= alunos.length) {
            return false;
        }
        alunos[quantidadeAlunos++] = aluno;
        return true;
    }

    public boolean adicionarProfessor(Professor professor) {
        if (professor == null) {
            return false;
        }
        if (quantidadeProfessores >= professores.length) {
            return false;
        }
        professores[quantidadeProfessores++] = professor;
        return true;
    }

    public boolean adicionarExercicio(Exercicio exercicio) {
        if (exercicio == null) {
            return false;
        }
        if (quantidadeExercicios >= exercicios.length) {
            return false;
        }
        exercicios[quantidadeExercicios++] = exercicio;
        return true;
    }

    public FichaTreino criarFichaTreino(Aluno aluno, String diaFicha) {
        if (aluno == null || diaFicha == null || diaFicha.isBlank()) {
            return null;
        }
        if (!contemAluno(aluno)) {
            return null;
        }
        Professor professor = aluno.getProfessorResponsavel();
        if (professor == null) {
            return null;
        }

        FichaTreino ficha = new FichaTreino(aluno, professor, diaFicha);
        if (!aluno.adicionarFichaTreino(ficha)) {
            return null;
        }
        return ficha;
    }

    private boolean contemAluno(Aluno aluno) {
        for (int i = 0; i < quantidadeAlunos; i++) {
            if (alunos[i] == aluno) {
                return true;
            }
        }
        return false;
    }

    public Aluno[] getAlunos() {
        return alunos;
    }

    public Professor[] getProfessores() {
        return professores;
    }

    public Exercicio[] getExercicios() {
        return exercicios;
    }

    public int getQuantidadeAlunos() {
        return quantidadeAlunos;
    }

    public int getQuantidadeProfessores() {
        return quantidadeProfessores;
    }

    public int getQuantidadeExercicios() {
        return quantidadeExercicios;
    }
}
