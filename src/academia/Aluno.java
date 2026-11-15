package academia;

public class Aluno extends Pessoa {

    private Professor professorResponsavel;
    private final FichaTreino[] fichasTreino = new FichaTreino[5];
    private int quantidadeFichas;

    public Aluno(String nome, String cpf) {
        super(nome, cpf);
    }

    @Override
    public String getDescricao() {
        return "Aluno: " + getNome() + " | CPF: " + getCpf();
    }

    public Professor getProfessorResponsavel() {
        return professorResponsavel;
    }

    public void setProfessorResponsavel(Professor professorResponsavel) {
        this.professorResponsavel = professorResponsavel;
    }

    public FichaTreino[] getFichasTreino() {
        return fichasTreino;
    }

    public int getQuantidadeFichas() {
        return quantidadeFichas;
    }

    public void adicionarFichaTreino(FichaTreino ficha) {
        if (ficha == null) {
            throw new IllegalArgumentException("A ficha não pode ser nula.");
        }
        if (quantidadeFichas >= fichasTreino.length) {
            throw new IllegalStateException("Limite de fichas de treino atingido.");
        }
        fichasTreino[quantidadeFichas++] = ficha;
    }

    public void ativarFichaTreino(FichaTreino ficha) {
        boolean encontrada = false;
        for (int i = 0; i < quantidadeFichas; i++) {
            if (fichasTreino[i] == ficha) {
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            throw new IllegalArgumentException("A ficha não pertence ao aluno.");
        }
        for (int i = 0; i < quantidadeFichas; i++) {
            fichasTreino[i].desativar();
        }
        ficha.ativar();
    }
}
