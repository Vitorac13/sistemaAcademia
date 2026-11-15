package academia;

public class ExercicioTreino {

    private final Exercicio exercicio;
    private final int series;
    private final int repeticoes;

    public ExercicioTreino(Exercicio exercicio, int series, int repeticoes) {
        if (exercicio == null) {
            throw new IllegalArgumentException("O exercício não pode ser nulo.");
        }
        if (series <= 0 || repeticoes <= 0) {
            throw new IllegalArgumentException("Séries e repetições devem ser maiores que zero.");
        }
        this.exercicio = exercicio;
        this.series = series;
        this.repeticoes = repeticoes;
    }

    public Exercicio getExercicio() {
        return exercicio;
    }

    public int getSeries() {
        return series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public int calcularTotalRepeticoes() {
        return series * repeticoes;
    }
}
