package academia;

public class FichaTreino {

    private final String diaFicha;
    private final Aluno aluno;
    private final Professor professor;
    private final ExercicioTreino[] exercicios = new ExercicioTreino[10];
    private int quantidadeExercicios;
    private boolean ativa;

    public FichaTreino(Aluno aluno, Professor professor, String diaFicha) {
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

    public boolean contemExercicio(Exercicio exercicio) {
        if (exercicio == null) {
            return false;
        }
        for (int i = 0; i < quantidadeExercicios; i++) {
            if (exercicios[i].getExercicio().getNome().equals(exercicio.getNome())) {
                return true;
            }
        }
        return false;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public boolean adicionarExercicio(ExercicioTreino exercicioTreino) {
        if (exercicioTreino == null) {
            return false;
        }
        if (quantidadeExercicios >= exercicios.length) {
            return false;
        }
        if (exercicioTreino.getExercicio() == null
                || exercicioTreino.getSeries() == null
                || exercicioTreino.getRepeticoes() == null
                || exercicioTreino.getSeries() <= 0
                || exercicioTreino.getRepeticoes() <= 0) {
            return false;
        }
        Double cargaKg = exercicioTreino.getCargaKg();
        if (cargaKg != null && (!Double.isFinite(cargaKg) || cargaKg <= 0)) {
            return false;
        }
        if (contemExercicio(exercicioTreino.getExercicio())) {
            return false;
        }
        exercicios[quantidadeExercicios++] = exercicioTreino;
        return true;
    }

    public long calcularTotalSeries() {
        return new ResumoTreino().totalSeries;
    }

    public Long calcularTotalRepeticoes() {
        return new ResumoTreino().totalRepeticoes;
    }

    public boolean ativar() {
        if (quantidadeExercicios == 0) {
            return false;
        }
        ativa = true;
        return true;
    }

    public void desativar() {
        ativa = false;
    }

    private final class ResumoTreino {

        private final long totalSeries;
        private final Long totalRepeticoes;

        private ResumoTreino() {
            long seriesCalculadas = 0;
            Long repeticoesCalculadas = 0L;
            for (int i = 0; i < quantidadeExercicios; i++) {
                ExercicioTreino exercicioTreino = exercicios[i];
                seriesCalculadas += exercicioTreino.getSeries();
                Long totalExercicio = exercicioTreino.calcularTotalRepeticoes();
                if (totalExercicio == null
                        || repeticoesCalculadas > Long.MAX_VALUE - totalExercicio) {
                    repeticoesCalculadas = null;
                    break;
                }
                repeticoesCalculadas += totalExercicio;
            }
            totalSeries = seriesCalculadas;
            totalRepeticoes = repeticoesCalculadas;
        }
    }
}
