package academia;

public class ExercicioMusculacao extends Exercicio {

    private final String grupoMuscular;

    public ExercicioMusculacao(String nome, String descricao, String grupoMuscular) {
        super(nome, descricao);
        if (grupoMuscular == null || grupoMuscular.isBlank()) {
            throw new IllegalArgumentException("O grupo muscular é obrigatório.");
        }
        this.grupoMuscular = grupoMuscular;
    }

    public String getGrupoMuscular() {
        return grupoMuscular;
    }

    @Override
    public String getCategoria() {
        return "Musculação";
    }

    @Override
    public String executar() {
        return getNome() + " (musculação; foco: " + grupoMuscular + "): " + getDescricao();
    }
}
