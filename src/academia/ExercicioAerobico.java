package academia;

public class ExercicioAerobico extends Exercicio {

    private final int duracaoMinutos;

    public ExercicioAerobico(String nome, String descricao, int duracaoMinutos) {
        super(nome, descricao);
        if (duracaoMinutos <= 0) {
            throw new IllegalArgumentException("A duração deve ser maior que zero.");
        }
        this.duracaoMinutos = duracaoMinutos;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    @Override
    public String getCategoria() {
        return "Aeróbico";
    }

    @Override
    public String executar() {
        return getNome() + " (aeróbico; duração: " + duracaoMinutos + " min): " + getDescricao();
    }
}
