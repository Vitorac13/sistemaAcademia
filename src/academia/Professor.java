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

    public boolean adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            return false;
        }
        for (int i = 0; i < quantidadeAlunos; i++) {
            if (alunos[i] == aluno) {
                return true;
            }
        }
        if (quantidadeAlunos >= alunos.length) {
            return false;
        }
        alunos[quantidadeAlunos++] = aluno;
        aluno.setProfessorResponsavel(this);
        return true;
    }
}
