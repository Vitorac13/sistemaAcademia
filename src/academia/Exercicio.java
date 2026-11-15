package academia;

public abstract class Exercicio implements Executavel {

    private final String nome;
    private final String descricao;

    protected Exercicio(String nome, String descricao) {
        if (nome == null || nome.isBlank() || descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Nome e descrição do exercício são obrigatórios.");
        }
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public abstract String getCategoria();
}
