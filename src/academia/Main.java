package academia;

public class Main {

    public static void main(String[] args) {
        Academia academia = new Academia();
        dadosTeste(academia);
        executarMenu(academia);
    }

    private static void executarMenu(Academia academia) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ", 0, 9);

            switch (opcao) {
                case 1:
                    cadastrarAluno(academia);
                    break;
                case 2:
                    cadastrarProfessor(academia);
                    break;
                case 3:
                    cadastrarExercicio(academia);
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
                    criarFichaTreino(academia);
                    break;
                case 9:
                    alterarStatusFicha(academia);
                    break;
                case 0:
                    IO.println("Programa encerrado.");
                    break;
                default:
                    IO.println("Opção inválida.");
                    break;
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        IO.println("\n=== SISTEMA DA ACADEMIA ===");
        IO.println("1 - Cadastrar aluno");
        IO.println("2 - Cadastrar professor");
        IO.println("3 - Cadastrar exercício");
        IO.println("4 - Listar alunos");
        IO.println("5 - Listar professores");
        IO.println("6 - Listar exercícios");
        IO.println("7 - Listar fichas de treino");
        IO.println("8 - Criar ficha de treino");
        IO.println("9 - Ativar/Desativar ficha de treino");
        IO.println("0 - Sair");
    }

    private static void cadastrarAluno(Academia academia) {
        if (academia.getQuantidadeAlunos() >= academia.getAlunos().length) {
            IO.println("Limite de alunos atingido.");
            return;
        }
        IO.println("\n--- CADASTRO DE ALUNO ---");
        Aluno aluno = new Aluno(lerTexto("Nome: "), lerTexto("CPF: "));
        if (!academia.adicionarAluno(aluno)) {
            IO.println("Não foi possível cadastrar o aluno.");
            return;
        }
        IO.println("Aluno cadastrado com sucesso.");
    }

    private static void cadastrarProfessor(Academia academia) {
        if (academia.getQuantidadeProfessores() >= academia.getProfessores().length) {
            IO.println("Limite de professores atingido.");
            return;
        }
        IO.println("\n--- CADASTRO DE PROFESSOR ---");
        Professor professor = new Professor(
                lerTexto("Nome: "), lerTexto("CPF: "));
        if (!academia.adicionarProfessor(professor)) {
            IO.println("Não foi possível cadastrar o professor.");
            return;
        }
        IO.println("Professor cadastrado com sucesso.");
    }

    private static void cadastrarExercicio(Academia academia) {
        if (academia.getQuantidadeExercicios() >= academia.getExercicios().length) {
            IO.println("Limite de exercícios atingido.");
            return;
        }
        IO.println("\n--- CADASTRO DE EXERCÍCIO ---");
        String nome = lerTexto("Nome: ");
        String descricao = lerTexto("Descrição: ");
        IO.println("1 - Musculação");
        IO.println("2 - Aeróbico");
        int categoria = lerInteiro("Categoria: ", 1, 2);

        Exercicio exercicio;
        if (categoria == 1) {
            String grupoMuscular = lerTexto("Grupo muscular: ");
            exercicio = new ExercicioMusculacao(nome, descricao, grupoMuscular);
        } else {
            int duracao = lerInteiro("Duração em minutos: ", 1, Integer.MAX_VALUE);
            exercicio = new ExercicioAerobico(nome, descricao, duracao);
        }
        if (!academia.adicionarExercicio(exercicio)) {
            IO.println("Não foi possível cadastrar o exercício.");
            return;
        }
        IO.println("Exercício cadastrado com sucesso.");
    }

    private static void listarPessoas(Academia academia, boolean listarAlunos) {
        Pessoa[] pessoas = listarAlunos ? academia.getAlunos() : academia.getProfessores();
        int quantidade = listarAlunos
                ? academia.getQuantidadeAlunos() : academia.getQuantidadeProfessores();
        String tipo = listarAlunos ? "alunos" : "professores";

        IO.println("\n--- " + tipo.toUpperCase() + " CADASTRADOS ---");
        if (quantidade == 0) {
            IO.println("Nenhum " + (listarAlunos ? "aluno" : "professor")
                    + " cadastrado.");
            return;
        }
        for (int i = 0; i < quantidade; i++) {
            IO.println(pessoas[i].getDescricao());
        }
    }

    private static void listarExercicios(Academia academia) {
        IO.println("\n--- EXERCÍCIOS CADASTRADOS ---");
        if (academia.getQuantidadeExercicios() == 0) {
            IO.println("Nenhum exercício cadastrado.");
            return;
        }
        for (int i = 0; i < academia.getQuantidadeExercicios(); i++) {
            Executavel atividade = academia.getExercicios()[i];
            IO.println(atividade.executar());
        }
    }

    private static void listarFichasTreino(Academia academia) {
        IO.println("\n--- FICHAS DE TREINO ---");
        if (academia.getQuantidadeAlunos() == 0) {
            IO.println("Nenhum aluno cadastrado.");
            return;
        }

        for (int i = 0; i < academia.getQuantidadeAlunos(); i++) {
            Aluno aluno = academia.getAlunos()[i];
            IO.println("\nFichas de " + aluno.getNome() + ":");
            if (aluno.getQuantidadeFichas() == 0) {
                IO.println("Este aluno não possui fichas de treino.");
                continue;
            }
            for (int j = 0; j < aluno.getQuantidadeFichas(); j++) {
                exibirFicha(aluno.getFichasTreino()[j]);
            }
        }
    }

    private static void criarFichaTreino(Academia academia)
             {
        Aluno aluno = selecionarAluno(academia);
        if (aluno == null) {
            return;
        }
        if (aluno.getQuantidadeFichas() >= aluno.getFichasTreino().length) {
            IO.println("Limite de fichas de treino deste aluno atingido.");
            return;
        }
        if (academia.getQuantidadeExercicios() == 0) {
            IO.println("Cadastre pelo menos um exercício antes de criar a ficha.");
            return;
        }

        Professor professor = aluno.getProfessorResponsavel();
        if (professor == null) {
            professor = selecionarProfessor(academia);
            if (professor == null) {
                return;
            }
            if (!professor.adicionarAluno(aluno)) {
                IO.println("Não foi possível associar o professor ao aluno.");
                return;
            }
        }

        String dia = lerTexto("Dia da semana da ficha: ");
        FichaTreino ficha = academia.criarFichaTreino(aluno, dia);
        if (ficha == null) {
            IO.println("Não foi possível criar a ficha de treino.");
            return;
        }
        String continuar;
        do {
            listarExercicios(academia);
            int indice = lerInteiro(
                    "Escolha o exercício (1-" + academia.getQuantidadeExercicios() + "): ",
                    1, academia.getQuantidadeExercicios()) - 1;
            int series = lerInteiro("Quantidade de séries: ", 1, Integer.MAX_VALUE);
            int repeticoes = lerInteiro(
                    "Repetições por série: ", 1, Integer.MAX_VALUE);
            Double cargaKg = lerCargaOpcional();

            Exercicio exercicioSelecionado = academia.getExercicios()[indice];
            if (ficha.contemExercicio(exercicioSelecionado)) {
                IO.println("Esta ficha já contém esse exercício.");
            } else if (ficha.getQuantidadeExercicios() >= ficha.getExercicios().length) {
                IO.println("Limite de exercícios da ficha atingido.");
                break;
            } else {
                boolean adicionado = ficha.adicionarExercicio(
                        new ExercicioTreino(exercicioSelecionado, series, repeticoes, cargaKg));
                if (adicionado) {
                    IO.println("Exercício adicionado à ficha.");
                } else {
                    IO.println("Não foi possível adicionar o exercício à ficha.");
                }
            }
            continuar = lerSimNao("Adicionar outro exercício? (s/n): ");
        } while (continuar.equals("s"));

        IO.println("Ficha de treino criada com sucesso.");
        exibirFicha(ficha);
    }

    private static void alterarStatusFicha(Academia academia) {
        Aluno aluno = selecionarAluno(academia);
        if (aluno == null) {
            return;
        }
        if (aluno.getQuantidadeFichas() == 0) {
            IO.println("Este aluno não possui fichas de treino.");
            return;
        }

        for (int i = 0; i < aluno.getQuantidadeFichas(); i++) {
            FichaTreino ficha = aluno.getFichasTreino()[i];
            IO.println((i + 1) + " - " + ficha.getDia()
                    + " | " + (ficha.isAtiva() ? "Ativa" : "Inativa"));
        }
        int indice = lerInteiro(
                "Escolha a ficha (1-" + aluno.getQuantidadeFichas() + "): ",
                1, aluno.getQuantidadeFichas()) - 1;
        FichaTreino ficha = aluno.getFichasTreino()[indice];

        if (ficha.isAtiva()) {
            ficha.desativar();
            IO.println("Ficha desativada com sucesso.");
        } else if (aluno.ativarFichaTreino(ficha)) {
            IO.println("Ficha ativada com sucesso.");
        } else {
            IO.println("Não foi possível ativar a ficha.");
        }
    }

    private static Aluno selecionarAluno(Academia academia) {
        if (academia.getQuantidadeAlunos() == 0) {
            IO.println("Nenhum aluno cadastrado.");
            return null;
        }
        for (int i = 0; i < academia.getQuantidadeAlunos(); i++) {
            IO.println((i + 1) + " - " + academia.getAlunos()[i].getNome());
        }
        int indice = lerInteiro(
                "Escolha o aluno (1-" + academia.getQuantidadeAlunos() + "): ",
                1, academia.getQuantidadeAlunos()) - 1;
        return academia.getAlunos()[indice];
    }

    private static Professor selecionarProfessor(Academia academia) {
        if (academia.getQuantidadeProfessores() == 0) {
            IO.println("Nenhum professor cadastrado.");
            return null;
        }
        IO.println("Selecione o professor responsável:");
        for (int i = 0; i < academia.getQuantidadeProfessores(); i++) {
            IO.println((i + 1) + " - " + academia.getProfessores()[i].getNome());
        }
        int indice = lerInteiro(
                "Escolha o professor (1-" + academia.getQuantidadeProfessores() + "): ",
                1, academia.getQuantidadeProfessores()) - 1;
        return academia.getProfessores()[indice];
    }

    private static void exibirFicha(FichaTreino ficha) {
        IO.println("\nDia: " + ficha.getDia());
        IO.println("Aluno: " + ficha.getAluno().getNome());
        IO.println("Professor: " + ficha.getProfessor().getNome());
        IO.println("Status: " + (ficha.isAtiva() ? "Ativa" : "Inativa"));
        IO.println("Exercícios:");
        for (int i = 0; i < ficha.getQuantidadeExercicios(); i++) {
            ExercicioTreino item = ficha.getExercicios()[i];
            String carga = item.getCargaKg() == null
                    ? "carga não informada" : item.getCargaKg() + " kg";
            IO.println("- " + item.getExercicio().getNome() + " | "
                    + item.getSeries() + " séries x " + item.getRepeticoes()
                    + " repetições | " + carga);
        }
        IO.println("Total de séries: " + ficha.calcularTotalSeries());
        Long totalRepeticoes = ficha.calcularTotalRepeticoes();
        if (totalRepeticoes == null) {
            IO.println("Total de repetições ultrapassa o limite suportado.");
        } else {
            IO.println("Total de repetições: " + totalRepeticoes);
        }
    }

    private static String lerTexto(String mensagem) {
        String valor;
        do {
            valor = lerLinha(mensagem);
            if (valor.isEmpty()) {
                IO.println("O valor não pode ficar vazio.");
            }
        } while (valor.isEmpty());
        return valor;
    }

    private static int lerInteiro(String mensagem, int minimo, int maximo) {
        while (true) {
            String texto = lerLinha(mensagem);
            Integer valor = converterInteiro(texto);
            if (valor == null) {
                IO.println("Digite um número inteiro válido.");
                continue;
            }
            if (valor >= minimo && valor <= maximo) {
                return valor;
            }
            IO.println("Escolha um valor entre " + minimo + " e " + maximo + ".");
        }
    }

    private static Integer converterInteiro(String texto) {
        if (texto.isEmpty()) {
            return null;
        }

        int valor = 0;
        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            if (caractere < '0' || caractere > '9') {
                return null;
            }
            int digito = caractere - '0';
            if (valor > (Integer.MAX_VALUE - digito) / 10) {
                return null;
            }
            valor = valor * 10 + digito;
        }
        return valor;
    }

    private static String lerSimNao(String mensagem) {
        while (true) {
            String resposta = lerLinha(mensagem);
            if (resposta.equalsIgnoreCase("s")) {
                return "s";
            }
            if (resposta.equalsIgnoreCase("n")) {
                return "n";
            }
            IO.println("Responda com 's' ou 'n'.");
        }
    }

    private static Double lerCargaOpcional() {
        while (true) {
            String texto = lerLinha(
                    "Carga por repetição em kg (Enter se não informada): ");
            if (texto.isEmpty()) {
                return null;
            }
            Double carga = converterCarga(texto);
            if (carga == null) {
                IO.println("Digite uma carga numérica válida.");
                continue;
            }
            return carga;
        }
    }

    private static Double converterCarga(String texto) {
        double carga = 0;
        double fatorDecimal = 0.1;
        boolean parteDecimal = false;
        boolean encontrouDigito = false;

        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            if (caractere == '.' && !parteDecimal) {
                parteDecimal = true;
                continue;
            }
            if (caractere < '0' || caractere > '9') {
                return null;
            }

            encontrouDigito = true;
            int digito = caractere - '0';
            if (parteDecimal) {
                carga += digito * fatorDecimal;
                fatorDecimal *= 0.1;
            } else {
                carga = carga * 10 + digito;
            }
            if (!Double.isFinite(carga)) {
                return null;
            }
        }

        if (!encontrouDigito || carga <= 0) {
            return null;
        }
        return carga;
    }

    private static String lerLinha(String mensagem) {
        return IO.readln(mensagem).trim();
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
