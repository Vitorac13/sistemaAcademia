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
* utilização de arrays para armazenar os dados.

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

O método `dadosTeste()` da classe `Main` prepara exemplos de alunos, professores, exercícios e uma ficha. O menu interativo permite consultar esses dados, cadastrar novos elementos e gerenciar fichas. A aplicação está organizada no pacote `academia` e utiliza Java 25 com a API de prévia `IO` para entrada e saída.

Para compilar e executar, habilite os recursos de prévia do JDK:

```powershell
javac --enable-preview --release 25 -encoding UTF-8 -d out src\academia\*.java
java --enable-preview -cp out academia.Main
```

## 4. Descrição das classes

### 4.1 Academia

A classe `Academia` é responsável pelo gerenciamento dos principais objetos do sistema.

Ela mantém arrays de alunos, professores e exercícios:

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

`ExercicioTreino` representa um exercício inserido em uma ficha, com séries e repetições (`Integer`) e uma carga opcional em quilogramas (`Double`). `FichaTreino` organiza esses itens, seu aluno e professor responsáveis, seu dia e status. O total de séries e repetições é calculado iterativamente por uma estrutura auxiliar interna.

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
        +adicionarFichaTreino(FichaTreino) boolean
        +ativarFichaTreino(FichaTreino) boolean
    }
    class Professor {
        -Aluno[] alunos
        +adicionarAluno(Aluno) boolean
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
        -Integer series
        -Integer repeticoes
        -Double cargaKg
        +calcularTotalRepeticoes() Long
    }
    class FichaTreino {
        -String diaFicha
        -Aluno aluno
        -Professor professor
        -ExercicioTreino[] exercicios
        -boolean ativa
        +contemExercicio(Exercicio) boolean
        +calcularTotalSeries() long
        +calcularTotalRepeticoes() Long
        +adicionarExercicio(ExercicioTreino) boolean
        +ativar() boolean
        +desativar() void
    }
    class ResumoTreino {
        -long totalSeries
        -Long totalRepeticoes
    }
    class Academia {
        -Aluno[] alunos
        -Professor[] professores
        -Exercicio[] exercicios
        +adicionarAluno(Aluno) boolean
        +adicionarProfessor(Professor) boolean
        +adicionarExercicio(Exercicio) boolean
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
    FichaTreino ..> ResumoTreino : calcula
```

`ResumoTreino` é uma classe interna privada não estática de `FichaTreino`: só existe para resumir os exercícios daquela ficha e pode acessar seus dados diretamente. Uma classe interna comum mantém uma referência implícita à instância externa; uma classe aninhada `static` não mantém essa referência e precisa receber explicitamente os dados de que necessita. Mantê-la privada encapsula um detalhe de implementação que não pertence ao domínio público.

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

As hierarquias `Pessoa` → `Aluno`/`Professor` e `Exercicio` → `ExercicioMusculacao`/`ExercicioAerobico` aplicam herança e classes abstratas. A interface `Executavel` define o contrato de execução dos exercícios. As chamadas a `getDescricao()` e `executar()` usam despacho polimórfico.

## 8. Unidade 3: refatoração e depuração

### Classes Wrapper, boxing e unboxing

`ExercicioTreino` usa `Integer` para séries e repetições e `Double` para a carga opcional. A passagem dos valores primitivos ao construtor realiza autoboxing. O método `FichaTreino.adicionarExercicio` verifica os valores obrigatórios antes de guardar o item; o cálculo usa os `Integer` após essa validação, demonstrando unboxing. A carga pode ser `null` para representar um dado não informado; a ficha verifica esse caso antes de exibi-la. Os totais usam `long` para comportar resultados maiores.

### Três trechos refatorados

1. **Cálculo da ficha:** antes, a soma era recursiva e o produto era feito em `int`, podendo transbordar.

   ```java
   return series * repeticoes;
   ```

   Agora, `ResumoTreino` percorre o array uma vez. O produto é promovido para `long` antes da multiplicação:

   ```java
   return (long) series * repeticoes;
   ```

   Antes de somar cada item, o resumo verifica se o total atual ultrapassaria o limite de `long`. Se ultrapassar, o resultado fica indisponível e a ficha informa isso claramente.

2. **Validação das entradas:** `converterInteiro` e `converterCarga` são métodos separados, cada um com a responsabilidade de validar seu tipo de dado. Os inteiros são verificados caractere a caractere antes de serem usados:

   ```java
   Integer valor = converterInteiro(texto);
   ```

   Essa separação mantém as mensagens específicas e facilita a manutenção do menu.

3. **Organização e duplicação:** antes, `listarPessoas` repetia a lógica para alunos e professores e `Main` mantinha uma busca própria de exercícios repetidos. Agora, a listagem compartilha um fluxo, e a regra pertence à ficha:

   ```java
   if (ficha.contemExercicio(exercicioSelecionado)) { ... }
   ```

   `FichaTreino.contemExercicio` também é reutilizado por `adicionarExercicio`.

**Dificuldades encontradas:** era necessário representar uma carga ainda não informada sem convertê-la acidentalmente de `null` para `double`; por isso, o campo opcional é verificado antes do uso. Também foi necessário promover o produto para `long` e verificar manualmente a soma para evitar overflow.

### Roteiro reproduzível para depuração na IDE

O caso-limite identificado é a multiplicação de séries por repetições em `int`: com 50.000 séries e 50.000 repetições, o código anterior produziria um resultado negativo por overflow, em vez de 2.500.000.000. Para demonstrar a investigação na IDE, crie uma ficha, adicione um exercício com esses valores e coloque breakpoints em `ExercicioTreino.calcularTotalRepeticoes()` e no construtor interno `FichaTreino.ResumoTreino()`. Inicie em Debug, inspecione `series`, `repeticoes` e o resultado, use Step Into para acompanhar o cálculo, Step Over para avançar o acumulador e Step Out para retornar à ficha. Após a correção, o total esperado é `2500000000`. Repita com carga em branco para observar `cargaKg == null` e confirmar que a exibição não tenta fazer unboxing desse valor.

As capturas de tela do depurador devem ser feitas pela equipe durante essa execução na IDE; elas não são geradas pelo código-fonte.
