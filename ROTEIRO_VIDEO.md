# Roteiro de apresentação em vídeo

O roteiro divide a apresentação entre cinco pessoas. Cada parte aborda uma alteração do projeto e sugere o que mostrar durante a gravação. Os nomes podem ser substituídos pelos nomes dos integrantes.

## Pessoa 1 — Hierarquia de pessoas

**Arquivos:** `src/academia/Pessoa.java`, `src/academia/Aluno.java`, `src/academia/Professor.java`

**Apresentar:**

- `Pessoa` é abstrata porque representa os dados comuns às pessoas, mas não um tipo concreto a ser cadastrado.
- Nome e CPF ficam definidos uma única vez na classe base.
- `Aluno` e `Professor` herdam esses dados e implementam `getDescricao()` de acordo com cada papel.
- A classe `Aluno` também mantém o professor responsável e as fichas de treino; `Professor` mantém os alunos que orienta.

**Demonstrar:** mostrar no código a declaração `extends Pessoa` e as duas implementações de `getDescricao()`.

## Pessoa 2 — Hierarquia de exercícios

**Arquivos:** `src/academia/Exercicio.java`, `src/academia/ExercicioMusculacao.java`, `src/academia/ExercicioAerobico.java`

**Apresentar:**

- `Exercicio` é abstrata e concentra nome e descrição, comuns aos exercícios.
- `ExercicioMusculacao` acrescenta o grupo muscular; `ExercicioAerobico` acrescenta a duração em minutos.
- Cada especialização apresenta sua categoria e descreve sua execução de forma própria.
- O cadastro do exemplo contém supino, agachamento e corrida, ilustrando mais de uma categoria.

**Demonstrar:** comparar os construtores e os métodos `getCategoria()` e `executar()` das duas especializações.

## Pessoa 3 — Interface e polimorfismo

**Arquivos:** `src/academia/Executavel.java`, `src/academia/Exercicio.java`, `src/academia/Main.java`

**Apresentar:**

- `Executavel` define o contrato `executar()`.
- `Exercicio` implementa esse contrato e as classes concretas fornecem comportamentos diferentes.
- Em `Main`, os objetos de exercício são tratados como `Executavel`; a chamada a `executar()` escolhe a implementação do objeto em tempo de execução, sem `instanceof` ou seleção por tipo.
- O vetor `Pessoa[]` também chama `getDescricao()` para objetos `Aluno` e `Professor`.

**Demonstrar:** localizar os laços que percorrem `Pessoa[]` e `Executavel` em `Main` e observar as saídas distintas.

## Pessoa 4 — Recursividade no cálculo da ficha

**Arquivos:** `src/academia/FichaTreino.java`, `src/academia/ExercicioTreino.java`

**Apresentar:**

- `ExercicioTreino.calcularTotalRepeticoes()` calcula séries vezes repetições de um exercício.
- `FichaTreino.calcularTotalRepeticoes()` percorre a lista recursivamente, somando o exercício atual ao resultado da chamada para o próximo índice.
- A condição de parada é o índice alcançar a quantidade de exercícios; nesse caso, o método retorna zero.
- No exemplo, supino tem `4 × 10` e agachamento `3 × 12`, resultando em `76` repetições.

**Demonstrar:** apontar a condição de parada e a chamada recursiva em `FichaTreino`, depois comparar a conta com o resultado impresso.

## Pessoa 5 — Integração e execução do sistema

**Arquivos:** `src/academia/Academia.java`, `src/academia/FichaTreino.java`, `src/academia/Main.java`

**Apresentar:**

- `Academia` guarda alunos, professores e exercícios e cria fichas para alunos cadastrados que já têm professor responsável.
- `Main` executa `dadosTeste()` para preparar alunos, professores, exercícios de musculação e aeróbicos e uma ficha ativa. Em seguida, mostra um menu interativo com `switch` para cadastrar e listar elementos, criar fichas e alterar seu status.
- O programa exibe as descrições das pessoas, a execução dos exercícios, o professor, o total de repetições e o status da ficha.
- A leitura do menu é feita por `Scanner`, utilizado somente em `Main`; as demais classes continuam sem dependência de entrada interativa.

**Demonstrar:** executar a aplicação e acompanhar as seções impressas. Para compilar e executar com Java 21 a partir da raiz do projeto:

```text
javac -d out src/academia/*.java
java -cp out academia.Main
```

## Sugestão de encerramento

Finalizar resumindo como as duas hierarquias representam os elementos da academia, como a interface permite executar exercícios diferentes de forma polimórfica e como a recursividade calcula o total da ficha.
