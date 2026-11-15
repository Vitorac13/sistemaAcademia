package academia;

public class Academia {

    private final Aluno[] alunos = new Aluno[10];
    private final Professor[] professores = new Professor[5];
    private final Exercicio[] exercicios = new Exercicio[30];
    private int quantidadeAlunos;
    private int quantidadeProfessores;
    private int quantidadeExercicios;

    public void adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("O aluno não pode ser nulo.");
        }
        if (quantidadeAlunos >= alunos.length) {
            throw new IllegalStateException("Limite de alunos atingido.");
        }
        alunos[quantidadeAlunos++] = aluno;
    }

    public void adicionarProfessor(Professor professor) {
        if (professor == null) {
            throw new IllegalArgumentException("O professor não pode ser nulo.");
        }
        if (quantidadeProfessores >= professores.length) {
            throw new IllegalStateException("Limite de professores atingido.");
        }
        professores[quantidadeProfessores++] = professor;
    }

    public void adicionarExercicio(Exercicio exercicio) {
        if (exercicio == null) {
            throw new IllegalArgumentException("O exercício não pode ser nulo.");
        }
        if (quantidadeExercicios >= exercicios.length) {
            throw new IllegalStateException("Limite de exercícios atingido.");
        }
        exercicios[quantidadeExercicios++] = exercicio;
    }

    public FichaTreino criarFichaTreino(Aluno aluno, String diaFicha) {
        if (aluno == null || diaFicha == null || diaFicha.isBlank()) {
            throw new IllegalArgumentException("Aluno e dia da ficha são obrigatórios.");
        }
        if (!contemAluno(aluno)) {
            throw new IllegalArgumentException("O aluno não está cadastrado na academia.");
        }
        Professor professor = aluno.getProfessorResponsavel();
        if (professor == null) {
            throw new IllegalStateException("O aluno precisa ter um professor responsável.");
        }

        FichaTreino ficha = new FichaTreino(aluno, professor, diaFicha);
        aluno.adicionarFichaTreino(ficha);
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
