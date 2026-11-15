package academia;

public class FichaTreino {

    private final String diaFicha;
    private final Aluno aluno;
    private final Professor professor;
    private final ExercicioTreino[] exercicios = new ExercicioTreino[10];
    private int quantidadeExercicios;
    private boolean ativa;

    public FichaTreino(Aluno aluno, Professor professor, String diaFicha) {
        if (aluno == null || professor == null || diaFicha == null || diaFicha.isBlank()) {
            throw new IllegalArgumentException("Aluno, professor e dia da ficha são obrigatórios.");
        }
        this.diaFicha = diaFicha;
        this.aluno = aluno;
        this.professor = professor;
    }

    public String getDia() {
        return diaFicha;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Professor getProfessor() {
        return professor;
    }

    public ExercicioTreino[] getExercicios() {
        return exercicios;
    }

    public int getQuantidadeExercicios() {
        return quantidadeExercicios;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void adicionarExercicio(ExercicioTreino exercicioTreino) {
        if (exercicioTreino == null) {
            throw new IllegalArgumentException("O exercício de treino não pode ser nulo.");
        }
        if (quantidadeExercicios >= exercicios.length) {
            throw new IllegalStateException("Limite de exercícios da ficha atingido.");
        }
        for (int i = 0; i < quantidadeExercicios; i++) {
            if (exercicios[i].getExercicio().getNome()
                    .equals(exercicioTreino.getExercicio().getNome())) {
                throw new IllegalArgumentException("A ficha já contém esse exercício.");
            }
        }
        exercicios[quantidadeExercicios++] = exercicioTreino;
    }

    public int calcularTotalRepeticoes() {
        return calcularTotalRepeticoes(0);
    }

    private int calcularTotalRepeticoes(int indice) {
        if (indice >= quantidadeExercicios) {
            return 0;
        }
        return exercicios[indice].calcularTotalRepeticoes()
                + calcularTotalRepeticoes(indice + 1);
    }

    public void ativar() {
        if (quantidadeExercicios == 0) {
            throw new IllegalStateException("A ficha de treino deve possuir pelo menos um exercício.");
        }
        ativa = true;
    }

    public void desativar() {
        ativa = false;
    }
}
