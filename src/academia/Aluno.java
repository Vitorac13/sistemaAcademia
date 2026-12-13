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

    public boolean adicionarFichaTreino(FichaTreino ficha) {
        if (ficha == null) {
            return false;
        }
        if (quantidadeFichas >= fichasTreino.length) {
            return false;
        }
        fichasTreino[quantidadeFichas++] = ficha;
        return true;
    }

    public boolean ativarFichaTreino(FichaTreino ficha) {
        boolean encontrada = false;
        if (ficha == null || ficha.getQuantidadeExercicios() == 0) {
            return false;
        }
        for (int i = 0; i < quantidadeFichas; i++) {
            if (fichasTreino[i] == ficha) {
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            return false;
        }
        for (int i = 0; i < quantidadeFichas; i++) {
            fichasTreino[i].desativar();
        }
        return ficha.ativar();
    }
}
