# Sistema de Academia

## 1. Descrição do problema

O projeto consiste no desenvolvimento de um sistema para gerenciamento de uma academia, utilizando Programação Orientada a Objetos.

O sistema busca representar os principais elementos envolvidos na elaboração e no acompanhamento de treinos, como alunos, professores, exercícios e fichas de treino. Dessa forma, é possível estabelecer relacionamentos entre esses elementos e organizar as informações de maneira estruturada.

## 2. Objetivo do sistema

O objetivo do sistema é permitir o gerenciamento de alunos, professores e exercícios, possibilitando também a criação e o gerenciamento de fichas de treino.

O projeto tem como finalidade aplicar conceitos de Programação Orientada a Objetos, principalmente:

* criação e utilização de classes e objetos;
* encapsulamento de atributos;
* relacionamentos entre objetos;
* organização das responsabilidades entre as classes;
* implementação de regras de negócio;
* utilização de recursos de depuração;
* utilização de recursividade de forma coerente com o problema.

## 3. Descrição das funcionalidades

O sistema possui as seguintes funcionalidades principais:

* Cadastro de alunos;
* Cadastro de professores;
* Cadastro de exercícios;
* Listagem de alunos;
* Listagem de professores;
* Listagem de exercícios;
* Criação de fichas de treino;
* Adição de exercícios às fichas de treino;
* Definição da quantidade de séries e repetições de cada exercício;
* Associação de um professor responsável a um aluno;
* Ativação e desativação de fichas de treino;
* Consulta das fichas de treino;
* Utilização de dados de teste para facilitar a execução e validação do sistema.

O método `dadosTeste()` da classe `Main` prepara exemplos de alunos, professores, exercícios e uma ficha. O menu interativo permite consultar esses dados, cadastrar novos elementos e gerenciar fichas. A aplicação está organizada no pacote `academia` e utiliza a sintaxe padrão do Java 21.

## 4. Descrição das classes

### 4.1 Academia

A classe `Academia` é responsável pelo gerenciamento dos principais objetos do sistema.

Ela mantém listas de alunos, professores e exercícios:

* `alunos: Aluno[]`;
* `professores: Professor[]`;
* `exercicios: Exercicio[]`.

Entre seus principais métodos estão:

* `adicionarAluno()`;
* `adicionarProfessor()`;
* `adicionarExercicio()`;
* `criarFichaTreino(Aluno, String)`;
* `getAlunos()`;
* `getProfessores()`;
* `getExercicios()`;
* métodos para consultar as quantidades cadastradas.

### 4.2 Pessoa, Aluno e Professor

`Pessoa` é uma classe abstrata que concentra nome e CPF e define o método abstrato `getDescricao()`. `Aluno` e `Professor` herdam essa classe e implementam descrições próprias.

Além dos dados herdados, `Aluno` mantém o professor responsável e suas fichas de treino. `Professor` mantém os alunos sob sua responsabilidade.

### 4.3 Exercício e especializações

`Exercicio` é uma classe abstrata que implementa a interface `Executavel` e concentra nome e descrição. As especializações `ExercicioMusculacao` e `ExercicioAerobico` acrescentam características específicas (grupo muscular e duração) e implementam `executar()` de formas diferentes.

### 4.4 ExercicioTreino e FichaTreino

`ExercicioTreino` representa um exercício inserido em uma ficha, com séries e repetições. `FichaTreino` organiza esses itens, seu aluno e professor responsáveis, seu dia e status. Também calcula recursivamente o total de repetições.

### 5. Relacionamentos entre as classes

O sistema utiliza diferentes tipos de relacionamentos entre suas classes. A classe `Academia` mantém coleções de alunos, professores e exercícios, caracterizando relacionamentos de agregação. A relação entre `Professor` e `Aluno` é uma associação, na qual um professor pode ser responsável por vários alunos.

Um `Aluno` pode possuir várias `FichaTreino`, e cada ficha está associada a um `Professor`. A relação entre `FichaTreino` e `ExercicioTreino` é de composição, pois os exercícios de treino representam elementos pertencentes à ficha. Por fim, `ExercicioTreino` possui uma associação com `Exercicio`, que representa o exercício cadastrado no sistema.

As cardinalidades utilizadas são:

* `Academia` 1 → 0..* `Aluno` — agregação;
* `Academia` 1 → 0..* `Professor` — agregação;
* `Academia` 1 → 0..* `Exercicio` — agregação;
* `Professor` 1 → 0..* `Aluno` — associação;
* `Aluno` 1 → 0..* `FichaTreino` — associação;
* `Professor` 1 → 0..* `FichaTreino` — associação;
* `FichaTreino` 1 → 0..* `ExercicioTreino` — composição;
* `ExercicioTreino` 1 → 1 `Exercicio` — associação.

#### Diagrama de classes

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

## 6. Regras de negócio

O sistema possui regras para representar o funcionamento básico de uma academia.

Entre as principais regras estão:

* Um aluno pode possuir um professor responsável;
* Um professor pode ser responsável por vários alunos;
* Um aluno pode possuir várias fichas de treino;
* Uma ficha de treino pertence a um aluno específico;
* Uma ficha de treino possui um professor responsável;
* Uma ficha de treino pode conter vários exercícios;
* Cada exercício de uma ficha possui uma quantidade definida de séries e repetições;
* Uma ficha de treino pode estar ativa ou desativada;
* Os atributos das classes são privados, sendo acessados por meio de métodos apropriados.

Essas regras permitem que os objetos mantenham informações relacionadas de forma coerente e evitam que os dados sejam acessados diretamente de maneira indiscriminada.

## 7. Conceitos de POO aplicados

As hierarquias `Pessoa` → `Aluno`/`Professor` e `Exercicio` → `ExercicioMusculacao`/`ExercicioAerobico` aplicam herança e classes abstratas. A interface `Executavel` define o contrato de execução dos exercícios. As chamadas a `getDescricao()` e `executar()` usam despacho polimórfico. A soma de repetições percorre a ficha recursivamente, com condição de parada ao alcançar o último exercício.

Para a descrição das alterações e instruções de execução, consulte [ALTERACOES_POO.md](./ALTERACOES_POO.md).
