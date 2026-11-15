package academia;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Academia academia = new Academia();
        dadosTeste(academia);
        Scanner scanner = new Scanner(System.in);
        executarMenu(academia, scanner);
    }

    private static void executarMenu(Academia academia, Scanner scanner) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro(scanner, "Escolha uma opção: ", 0, 9);

            switch (opcao) {
                case 1:
                    cadastrarAluno(academia, scanner);
                    break;
                case 2:
                    cadastrarProfessor(academia, scanner);
                    break;
                case 3:
                    cadastrarExercicio(academia, scanner);
                    break;
                case 4:
                    listarPessoas(academia, true);
                    break;
                case 5:
                    listarPessoas(academia, false);
                    break;
                case 6:
                    listarExercicios(academia);
                    break;
                case 7:
                    listarFichasTreino(academia);
                    break;
                case 8:
                    criarFichaTreino(academia, scanner);
                    break;
                case 9:
                    alterarStatusFicha(academia, scanner);
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA DA ACADEMIA ===");
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Cadastrar professor");
        System.out.println("3 - Cadastrar exercício");
        System.out.println("4 - Listar alunos");
        System.out.println("5 - Listar professores");
        System.out.println("6 - Listar exercícios");
        System.out.println("7 - Listar fichas de treino");
        System.out.println("8 - Criar ficha de treino");
        System.out.println("9 - Ativar/Desativar ficha de treino");
        System.out.println("0 - Sair");
    }

    private static void cadastrarAluno(Academia academia, Scanner scanner) {
        if (academia.getQuantidadeAlunos() >= academia.getAlunos().length) {
            System.out.println("Limite de alunos atingido.");
            return;
        }
        System.out.println("\n--- CADASTRO DE ALUNO ---");
        Aluno aluno = new Aluno(lerTexto(scanner, "Nome: "), lerTexto(scanner, "CPF: "));
        academia.adicionarAluno(aluno);
        System.out.println("Aluno cadastrado com sucesso.");
    }

    private static void cadastrarProfessor(Academia academia, Scanner scanner) {
        if (academia.getQuantidadeProfessores() >= academia.getProfessores().length) {
            System.out.println("Limite de professores atingido.");
            return;
        }
        System.out.println("\n--- CADASTRO DE PROFESSOR ---");
        Professor professor = new Professor(
                lerTexto(scanner, "Nome: "), lerTexto(scanner, "CPF: "));
        academia.adicionarProfessor(professor);
        System.out.println("Professor cadastrado com sucesso.");
    }

    private static void cadastrarExercicio(Academia academia, Scanner scanner) {
        if (academia.getQuantidadeExercicios() >= academia.getExercicios().length) {
            System.out.println("Limite de exercícios atingido.");
            return;
        }
        System.out.println("\n--- CADASTRO DE EXERCÍCIO ---");
        String nome = lerTexto(scanner, "Nome: ");
        String descricao = lerTexto(scanner, "Descrição: ");
        System.out.println("1 - Musculação");
        System.out.println("2 - Aeróbico");
        int categoria = lerInteiro(scanner, "Categoria: ", 1, 2);

        Exercicio exercicio;
        if (categoria == 1) {
            String grupoMuscular = lerTexto(scanner, "Grupo muscular: ");
            exercicio = new ExercicioMusculacao(nome, descricao, grupoMuscular);
        } else {
            int duracao = lerInteiro(scanner, "Duração em minutos: ", 1, Integer.MAX_VALUE);
            exercicio = new ExercicioAerobico(nome, descricao, duracao);
        }
        academia.adicionarExercicio(exercicio);
        System.out.println("Exercício cadastrado com sucesso.");
    }

    private static void listarPessoas(Academia academia, boolean listarAlunos) {
        if (listarAlunos) {
            System.out.println("\n--- ALUNOS CADASTRADOS ---");
            if (academia.getQuantidadeAlunos() == 0) {
                System.out.println("Nenhum aluno cadastrado.");
                return;
            }
            for (int i = 0; i < academia.getQuantidadeAlunos(); i++) {
                Pessoa pessoa = academia.getAlunos()[i];
                System.out.println(pessoa.getDescricao());
            }
            return;
        }

        System.out.println("\n--- PROFESSORES CADASTRADOS ---");
        if (academia.getQuantidadeProfessores() == 0) {
            System.out.println("Nenhum professor cadastrado.");
            return;
        }
        for (int i = 0; i < academia.getQuantidadeProfessores(); i++) {
            Pessoa pessoa = academia.getProfessores()[i];
            System.out.println(pessoa.getDescricao());
        }
    }

    private static void listarExercicios(Academia academia) {
        System.out.println("\n--- EXERCÍCIOS CADASTRADOS ---");
        if (academia.getQuantidadeExercicios() == 0) {
            System.out.println("Nenhum exercício cadastrado.");
            return;
        }
        for (int i = 0; i < academia.getQuantidadeExercicios(); i++) {
            Executavel atividade = academia.getExercicios()[i];
            System.out.println(atividade.executar());
        }
    }

    private static void listarFichasTreino(Academia academia) {
        System.out.println("\n--- FICHAS DE TREINO ---");
        if (academia.getQuantidadeAlunos() == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (int i = 0; i < academia.getQuantidadeAlunos(); i++) {
            Aluno aluno = academia.getAlunos()[i];
            System.out.println("\nFichas de " + aluno.getNome() + ":");
            if (aluno.getQuantidadeFichas() == 0) {
                System.out.println("Este aluno não possui fichas de treino.");
                continue;
            }
            for (int j = 0; j < aluno.getQuantidadeFichas(); j++) {
                exibirFicha(aluno.getFichasTreino()[j]);
            }
        }
    }

    private static void criarFichaTreino(Academia academia, Scanner scanner) {
        Aluno aluno = selecionarAluno(academia, scanner);
        if (aluno == null) {
            return;
        }
        if (aluno.getQuantidadeFichas() >= aluno.getFichasTreino().length) {
            System.out.println("Limite de fichas de treino deste aluno atingido.");
            return;
        }
        if (academia.getQuantidadeExercicios() == 0) {
            System.out.println("Cadastre pelo menos um exercício antes de criar a ficha.");
            return;
        }

        Professor professor = aluno.getProfessorResponsavel();
        if (professor == null) {
            professor = selecionarProfessor(academia, scanner);
            if (professor == null) {
                return;
            }
            professor.adicionarAluno(aluno);
        }

        String dia = lerTexto(scanner, "Dia da semana da ficha: ");
        FichaTreino ficha = academia.criarFichaTreino(aluno, dia);
        String continuar;
        do {
            listarExercicios(academia);
            int indice = lerInteiro(
                    scanner, "Escolha o exercício (1-" + academia.getQuantidadeExercicios() + "): ",
                    1, academia.getQuantidadeExercicios()) - 1;
            int series = lerInteiro(scanner, "Quantidade de séries: ", 1, Integer.MAX_VALUE);
            int repeticoes = lerInteiro(scanner, "Repetições por série: ", 1, Integer.MAX_VALUE);

            Exercicio exercicioSelecionado = academia.getExercicios()[indice];
            if (fichaContemExercicio(ficha, exercicioSelecionado)) {
                System.out.println("Esta ficha já contém esse exercício.");
            } else if (ficha.getQuantidadeExercicios() >= ficha.getExercicios().length) {
                System.out.println("Limite de exercícios da ficha atingido.");
                break;
            } else {
                ficha.adicionarExercicio(
                        new ExercicioTreino(exercicioSelecionado, series, repeticoes));
                System.out.println("Exercício adicionado à ficha.");
            }
            continuar = lerSimNao(scanner, "Adicionar outro exercício? (s/n): ");
        } while (continuar.equals("s"));

        System.out.println("Ficha de treino criada com sucesso.");
        exibirFicha(ficha);
    }

    private static boolean fichaContemExercicio(FichaTreino ficha, Exercicio exercicio) {
        for (int i = 0; i < ficha.getQuantidadeExercicios(); i++) {
            if (ficha.getExercicios()[i].getExercicio().getNome()
                    .equals(exercicio.getNome())) {
                return true;
            }
        }
        return false;
    }

    private static void alterarStatusFicha(Academia academia, Scanner scanner) {
        Aluno aluno = selecionarAluno(academia, scanner);
        if (aluno == null) {
            return;
        }
        if (aluno.getQuantidadeFichas() == 0) {
            System.out.println("Este aluno não possui fichas de treino.");
            return;
        }

        for (int i = 0; i < aluno.getQuantidadeFichas(); i++) {
            FichaTreino ficha = aluno.getFichasTreino()[i];
            System.out.println((i + 1) + " - " + ficha.getDia()
                    + " | " + (ficha.isAtiva() ? "Ativa" : "Inativa"));
        }
        int indice = lerInteiro(
                scanner, "Escolha a ficha (1-" + aluno.getQuantidadeFichas() + "): ",
                1, aluno.getQuantidadeFichas()) - 1;
        FichaTreino ficha = aluno.getFichasTreino()[indice];

        if (ficha.isAtiva()) {
            ficha.desativar();
            System.out.println("Ficha desativada com sucesso.");
        } else {
            aluno.ativarFichaTreino(ficha);
            System.out.println("Ficha ativada com sucesso.");
        }
    }

    private static Aluno selecionarAluno(Academia academia, Scanner scanner) {
        if (academia.getQuantidadeAlunos() == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return null;
        }
        for (int i = 0; i < academia.getQuantidadeAlunos(); i++) {
            System.out.println((i + 1) + " - " + academia.getAlunos()[i].getNome());
        }
        int indice = lerInteiro(
                scanner, "Escolha o aluno (1-" + academia.getQuantidadeAlunos() + "): ",
                1, academia.getQuantidadeAlunos()) - 1;
        return academia.getAlunos()[indice];
    }

    private static Professor selecionarProfessor(Academia academia, Scanner scanner) {
        if (academia.getQuantidadeProfessores() == 0) {
            System.out.println("Nenhum professor cadastrado.");
            return null;
        }
        System.out.println("Selecione o professor responsável:");
        for (int i = 0; i < academia.getQuantidadeProfessores(); i++) {
            System.out.println((i + 1) + " - " + academia.getProfessores()[i].getNome());
        }
        int indice = lerInteiro(
                scanner, "Escolha o professor (1-" + academia.getQuantidadeProfessores() + "): ",
                1, academia.getQuantidadeProfessores()) - 1;
        return academia.getProfessores()[indice];
    }

    private static void exibirFicha(FichaTreino ficha) {
        System.out.println("\nDia: " + ficha.getDia());
        System.out.println("Aluno: " + ficha.getAluno().getNome());
        System.out.println("Professor: " + ficha.getProfessor().getNome());
        System.out.println("Status: " + (ficha.isAtiva() ? "Ativa" : "Inativa"));
        System.out.println("Exercícios:");
        for (int i = 0; i < ficha.getQuantidadeExercicios(); i++) {
            ExercicioTreino item = ficha.getExercicios()[i];
            System.out.println("- " + item.getExercicio().getNome() + " | "
                    + item.getSeries() + " séries x " + item.getRepeticoes() + " repetições");
        }
        System.out.println("Total de repetições: " + ficha.calcularTotalRepeticoes());
    }

    private static String lerTexto(Scanner scanner, String mensagem) {
        String valor;
        do {
            System.out.print(mensagem);
            valor = scanner.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("O valor não pode ficar vazio.");
            }
        } while (valor.isEmpty());
        return valor;
    }

    private static int lerInteiro(Scanner scanner, String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            if (!scanner.hasNextLine()) {
                System.out.println("\nFim da entrada; encerrando o menu.");
                System.exit(0);
                return 0;
            }
            String entrada = scanner.nextLine().trim();
            Scanner leitorEntrada = new Scanner(entrada);
            boolean inteiroValido = leitorEntrada.hasNextInt();
            int valor = inteiroValido ? leitorEntrada.nextInt() : 0;
            boolean possuiConteudoAdicional = leitorEntrada.hasNext();
            leitorEntrada.close();

            if (!inteiroValido) {
                System.out.println("Digite um número inteiro válido.");
                continue;
            }
            if (possuiConteudoAdicional) {
                System.out.println("Digite somente um número inteiro.");
                continue;
            }
            if (valor >= minimo && valor <= maximo) {
                return valor;
            }
            System.out.println("Escolha um valor entre " + minimo + " e " + maximo + ".");
        }
    }

    private static String lerSimNao(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String resposta = scanner.nextLine().trim();
            if (resposta.equalsIgnoreCase("s")) {
                return "s";
            }
            if (resposta.equalsIgnoreCase("n")) {
                return "n";
            }
            System.out.println("Responda com 's' ou 'n'.");
        }
    }

    private static void dadosTeste(Academia academia) {
        Professor professor1 = new Professor("Carlos Mendes", "11111111111");
        Professor professor2 = new Professor("Ana Paula", "22222222222");
        academia.adicionarProfessor(professor1);
        academia.adicionarProfessor(professor2);

        Aluno aluno1 = new Aluno("João Silva", "33333333333");
        Aluno aluno2 = new Aluno("Maria Santos", "44444444444");
        Aluno aluno3 = new Aluno("Pedro Oliveira", "55555555555");
        Aluno aluno4 = new Aluno("Lucca Costa", "66666666666");
        academia.adicionarAluno(aluno1);
        academia.adicionarAluno(aluno2);
        academia.adicionarAluno(aluno3);
        academia.adicionarAluno(aluno4);

        professor1.adicionarAluno(aluno1);
        professor1.adicionarAluno(aluno2);
        professor2.adicionarAluno(aluno3);
        professor2.adicionarAluno(aluno4);

        ExercicioMusculacao exercicio1 = new ExercicioMusculacao(
                "Supino reto", "Exercício para peitoral realizado com barra", "Peitoral");
        ExercicioMusculacao exercicio2 = new ExercicioMusculacao(
                "Agachamento livre", "Exercício para pernas realizado com barra", "Pernas");
        ExercicioMusculacao exercicio3 = new ExercicioMusculacao(
                "Rosca direta", "Exercício para bíceps realizado com barra", "Bíceps");
        ExercicioMusculacao exercicio4 = new ExercicioMusculacao(
                "Puxada frontal", "Exercício para costas realizado na polia", "Costas");
        ExercicioMusculacao exercicio5 = new ExercicioMusculacao(
                "Desenvolvimento", "Exercício para ombros realizado com pesos", "Ombros");
        ExercicioAerobico exercicio6 = new ExercicioAerobico(
                "Corrida", "Corrida leve na esteira", 20);
        academia.adicionarExercicio(exercicio1);
        academia.adicionarExercicio(exercicio2);
        academia.adicionarExercicio(exercicio3);
        academia.adicionarExercicio(exercicio4);
        academia.adicionarExercicio(exercicio5);
        academia.adicionarExercicio(exercicio6);

        FichaTreino ficha = academia.criarFichaTreino(aluno1, "Segunda-feira");
        ficha.adicionarExercicio(new ExercicioTreino(exercicio1, 4, 10));
        ficha.adicionarExercicio(new ExercicioTreino(exercicio2, 4, 12));
        ficha.adicionarExercicio(new ExercicioTreino(exercicio3, 3, 10));
        aluno1.ativarFichaTreino(ficha);
    }
}
