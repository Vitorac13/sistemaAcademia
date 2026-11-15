package academia;

public abstract class Pessoa {

    private final String nome;
    private final String cpf;

    protected Pessoa(String nome, String cpf) {
        if (nome == null || nome.isBlank() || cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException("Nome e CPF são obrigatórios.");
        }
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public abstract String getDescricao();
}
