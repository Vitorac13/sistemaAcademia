# Evolução do Sistema de Gestão de Academia

## Herança e classes abstratas

- `Pessoa` é abstrata e reúne nome e CPF, além de declarar `getDescricao()`. `Aluno` e `Professor` herdam esses dados e implementam descrições próprias.
- `Exercicio` é abstrata e reúne nome e descrição. `ExercicioMusculacao` e `ExercicioAerobico` acrescentam, respectivamente, grupo muscular e duração, além de fornecer categorias e execuções específicas.

## Interface e polimorfismo

`Executavel` define o contrato `executar()`, implementado pelas especializações de `Exercicio`. Em `Main`, referências do tipo `Executavel` executam exercícios de musculação e aeróbicos sem verificar suas classes concretas. O vetor `Pessoa[]` também demonstra a chamada polimórfica de `getDescricao()` para alunos e professores.

## Recursividade

`FichaTreino.calcularTotalRepeticoes()` percorre recursivamente os exercícios da ficha e soma séries vezes repetições. A condição de parada ocorre quando o índice alcança a quantidade de exercícios; cada chamada avança para o próximo índice.

## Diagrama de classes

```mermaid
classDiagram
    class Pessoa {
        <<abstract>>
        -String nome
        -String cpf
        +getNome() String
        +getCpf() String
        +getDescricao() String*
    }
    class Aluno {
        -Professor professorResponsavel
        -FichaTreino[] fichasTreino
        +adicionarFichaTreino(FichaTreino) void
        +ativarFichaTreino(FichaTreino) void
    }
    class Professor {
        -Aluno[] alunos
        +adicionarAluno(Aluno) void
    }
    class Executavel {
        <<interface>>
        +executar() String
    }
    class Exercicio {
        <<abstract>>
        -String nome
        -String descricao
        +getCategoria() String*
        +executar() String*
    }
    class ExercicioMusculacao {
        -String grupoMuscular
        +getCategoria() String
        +executar() String
    }
    class ExercicioAerobico {
        -int duracaoMinutos
        +getCategoria() String
        +executar() String
    }
    class ExercicioTreino {
        -Exercicio exercicio
        -int series
        -int repeticoes
        +calcularTotalRepeticoes() int
    }
    class FichaTreino {
        -String diaFicha
        -Aluno aluno
        -Professor professor
        -ExercicioTreino[] exercicios
        -boolean ativa
        +adicionarExercicio(ExercicioTreino) void
        +calcularTotalRepeticoes() int
        +ativar() void
        +desativar() void
    }
    class Academia {
        -Aluno[] alunos
        -Professor[] professores
        -Exercicio[] exercicios
        +adicionarAluno(Aluno) void
        +adicionarProfessor(Professor) void
        +adicionarExercicio(Exercicio) void
        +criarFichaTreino(Aluno, String) FichaTreino
    }

    Pessoa <|-- Aluno
    Pessoa <|-- Professor
    Executavel <|.. Exercicio
    Exercicio <|-- ExercicioMusculacao
    Exercicio <|-- ExercicioAerobico
    Academia o-- Aluno
    Academia o-- Professor
    Academia o-- Exercicio
    Professor "1" --> "0..*" Aluno : orienta
    Aluno "1" --> "0..*" FichaTreino : possui
    Professor "1" --> "0..*" FichaTreino : elabora
    FichaTreino "1" *-- "0..*" ExercicioTreino
    ExercicioTreino "*" --> "1" Exercicio
```