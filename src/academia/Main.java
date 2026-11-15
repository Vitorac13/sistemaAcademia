package academia;

public class Main {

    public static void main(String[] args) {
        Academia academia = new Academia();

        Professor professor = new Professor("Carlos Mendes", "11111111111");
        Aluno aluno = new Aluno("João Silva", "33333333333");
        academia.adicionarProfessor(professor);
        academia.adicionarAluno(aluno);
        professor.adicionarAluno(aluno);

        ExercicioMusculacao supino = new ExercicioMusculacao(
                "Supino reto", "Exercício para peitoral realizado com barra", "Peitoral");
        ExercicioMusculacao agachamento = new ExercicioMusculacao(
                "Agachamento livre", "Exercício para pernas realizado com barra", "Pernas");
        ExercicioAerobico corrida = new ExercicioAerobico(
                "Corrida", "Corrida leve na esteira", 20);
        academia.adicionarExercicio(supino);
        academia.adicionarExercicio(agachamento);
        academia.adicionarExercicio(corrida);

        FichaTreino ficha = academia.criarFichaTreino(aluno, "Segunda-feira");
        ficha.adicionarExercicio(new ExercicioTreino(supino, 4, 10));
        ficha.adicionarExercicio(new ExercicioTreino(agachamento, 3, 12));
        aluno.ativarFichaTreino(ficha);

        System.out.println("=== Pessoas cadastradas ===");
        Pessoa[] pessoas = {aluno, professor};
        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa.getDescricao());
        }

        System.out.println("\n=== Exercícios disponíveis ===");
        for (int i = 0; i < academia.getQuantidadeExercicios(); i++) {
            Executavel atividade = academia.getExercicios()[i];
            System.out.println(atividade.executar());
        }

        System.out.println("\nFicha de " + aluno.getNome() + " - " + ficha.getDia());
        System.out.println("Professor: " + ficha.getProfessor().getNome());
        System.out.println("Total de repetições: " + ficha.calcularTotalRepeticoes());
        System.out.println("Status: " + (ficha.isAtiva() ? "Ativa" : "Inativa"));
    }
}
