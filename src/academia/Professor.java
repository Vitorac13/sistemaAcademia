package academia;

public class Professor extends Pessoa {

    private final Aluno[] alunos = new Aluno[10];
    private int quantidadeAlunos;

    public Professor(String nome, String cpf) {
        super(nome, cpf);
    }

    @Override
    public String getDescricao() {
        return "Professor: " + getNome() + " | CPF: " + getCpf();
    }

    public Aluno[] getAlunos() {
        return alunos;
    }

    public int getQuantidadeAlunos() {
        return quantidadeAlunos;
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("O aluno não pode ser nulo.");
        }
        for (int i = 0; i < quantidadeAlunos; i++) {
            if (alunos[i] == aluno) {
                return;
            }
        }
        if (quantidadeAlunos >= alunos.length) {
            throw new IllegalStateException("Limite de alunos deste professor atingido.");
        }
        alunos[quantidadeAlunos++] = aluno;
        aluno.setProfessorResponsavel(this);
    }
}
