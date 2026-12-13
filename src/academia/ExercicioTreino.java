package academia;

public class ExercicioTreino {

    private final Exercicio exercicio;
    private final Integer series;
    private final Integer repeticoes;
    private final Double cargaKg;

    public ExercicioTreino(Exercicio exercicio, Integer series, Integer repeticoes) {
        this(exercicio, series, repeticoes, null);
    }

    public ExercicioTreino(
            Exercicio exercicio, Integer series, Integer repeticoes, Double cargaKg) {
        this.exercicio = exercicio;
        this.series = series;
        this.repeticoes = repeticoes;
        this.cargaKg = cargaKg;
    }

    public Exercicio getExercicio() {
        return exercicio;
    }

    public Integer getSeries() {
        return series;
    }

    public Integer getRepeticoes() {
        return repeticoes;
    }

    public Double getCargaKg() {
        return cargaKg;
    }

    public Long calcularTotalRepeticoes() {
        if (series == null || repeticoes == null || series <= 0 || repeticoes <= 0) {
            return null;
        }
        return (long) series * repeticoes;
    }
}
