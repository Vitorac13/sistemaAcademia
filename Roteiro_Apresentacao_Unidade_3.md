# Roteiro de apresentação — Unidade 3

**Projeto:** Sistema de Gestão de Academia  
**Formato:** vídeo com gravação de tela e apresentação dos cinco integrantes  
**Duração planejada:** 18 minutos e 30 segundos  
**Meta:** cada integrante fala por pelo menos 3 minutos e apresenta modificações implementadas.

> **Lembrete obrigatório:** cada pessoa deve começar sua parte dizendo seu nome e explicando brevemente sua participação. Como a atividade pede que todos apareçam no vídeo, incluam a câmera de cada integrante (por exemplo, em uma janela sobre a gravação da tela) ou uma breve apresentação visual no início da respectiva parte.

## Divisão de tempo

| Integrante | Parte principal | Duração | Tempo acumulado |
|---|---|---:|---:|
| 1 | Entrada do menu e fluxo de criação da ficha | 3 min 30 s | 0:00–3:30 |
| 2 | Refatoração do cálculo e correção de overflow | 3 min 30 s | 3:30–7:00 |
| 3 | Classes Wrapper, `null` e classe interna | 3 min 30 s | 7:00–10:30 |
| 4 | Investigação com Debug e validação da correção | 4 min | 10:30–14:30 |
| 5 | Três refatorações, UML e conclusão | 4 min | 14:30–18:30 |

Os tempos incluem fala e demonstração na tela. Não acelerem a leitura para encerrar antes do tempo mínimo.

## Onde cada critério será demonstrado

- **Classes internas:** integrante 3, em `FichaTreino.ResumoTreino`.
- **Classes Wrapper, boxing e unboxing:** integrante 3, em `ExercicioTreino` e no cálculo do resumo.
- **Refatoração e boas práticas:** integrante 2, no cálculo da ficha; integrante 5, nos três exemplos de Clean Code.
- **Debug:** integrante 4, com inspeção de variáveis, comandos de passo e verificação do resultado.

---

## Integrante 1 — Validação de entradas e criação da ficha

**Duração: 3 min 30 s**  
**Arquivos:** [`Main.java`](src/academia/Main.java) e, para a regra da ficha, [`FichaTreino.java`](src/academia/FichaTreino.java).

### 0:00–0:25 — Apresentação

> “Olá, eu sou **[nome]**. Minha parte mostra as melhorias na validação das entradas e no fluxo de criação da ficha. Minha contribuição foi separar a validação de números inteiros e da carga em métodos próprios, mantendo o comportamento esperado do menu.”

### 0:25–1:50 — Mostrar a implementação

Na tela, abra `Main.java` e mostre:

- `lerInteiro` e `converterInteiro`, que conferem cada algarismo e a faixa numérica.
- `lerCargaOpcional` e `converterCarga`, que verificam o valor decimal.
- A mensagem apresentada ao usuário quando uma entrada é inválida.

> “A validação do inteiro é feita caractere a caractere. Além de rejeitar letras e símbolos, o método verifica se o número cabe em `Integer` antes de continuar. Assim, entradas grandes demais não provocam erro no cálculo e a pessoa recebe uma orientação para tentar novamente.”

> “Na criação da ficha, a carga é opcional. Se for deixada em branco, ela fica como `null`; se for preenchida, `converterCarga` confere os algarismos, o ponto decimal e se o valor é positivo. O fluxo também continua usando arrays para armazenar os dados.”

### 1:50–3:10 — Demonstração

Execute o sistema. No menu, digite `abc` e depois um inteiro acima do limite para demonstrar as duas mensagens de validação. Em seguida, digite `0`. Se houver tempo, crie uma ficha com valores pequenos e deixe a carga em branco.

> “Esse teste confirma que a validação diferencia texto de números e também confere o limite numérico. Na ficha, a carga em branco é aceita como informação opcional e será tratada como `null`.”

### 3:10–3:30 — Transição

> “Com a entrada ajustada, o próximo integrante vai mostrar a mudança no cálculo das séries e repetições.”

---

## Integrante 2 — Refatoração do cálculo e correção de overflow

**Duração: 3 min 30 s**  
**Arquivos:** [`ExercicioTreino.java`](src/academia/ExercicioTreino.java) e [`FichaTreino.java`](src/academia/FichaTreino.java).

### 0:00–0:20 — Apresentação

> “Olá, eu sou **[nome]**. Vou apresentar a refatoração do cálculo de séries e repetições e o problema de overflow que identificamos nessa funcionalidade.”

### 0:20–1:40 — Comparar a lógica

Mostre `calcularTotalRepeticoes` em `ExercicioTreino.java` e os métodos de total em `FichaTreino.java`.

> “Cada item de treino calcula séries vezes repetições. Na versão anterior, o produto e a soma da ficha eram feitos em `int`. Quando o resultado passa da capacidade desse tipo, pode ocorrer overflow e aparecer um total incorreto, inclusive negativo.”

Mostre a diferença no cálculo:

```java
// Antes
return series * repeticoes;

// Depois
return (long) series * repeticoes;
```

> “A conversão para `long` acontece antes da multiplicação, então o produto é calculado com uma faixa maior. Para somar cada item, o resumo compara o total atual com o limite de `long` antes de adicionar. Se o total ultrapassar esse limite, a ficha informa que o resultado não está disponível, sem mostrar um valor incorreto.”

Explique também que a ficha usa um percurso iterativo do array, evitando recursão desnecessária para somar seus exercícios.

### 1:40–3:10 — Mostrar o resultado

Mostre a ficha de demonstração e o total normal. Em seguida, explique o caso de teste grande que será usado na depuração:

> “Com 50.000 séries e 50.000 repetições, o resultado correto é 2.500.000.000. Esse valor não cabe em `int`, mas cabe em `long`. Vamos acompanhar a execução desse mesmo caso no depurador na parte seguinte.”

Não é necessário deixar uma ficha com valores extremos como dado permanente: use o caso apenas para demonstrar a correção.

### 3:10–3:30 — Transição

> “Além do tipo do resultado, também usamos Wrapper para representar os dados do exercício. O próximo integrante explica essa escolha e a classe interna.”

---

## Integrante 3 — Classes Wrapper, Boxing, Unboxing e classe interna

**Duração: 3 min 30 s**  
**Arquivos:** [`ExercicioTreino.java`](src/academia/ExercicioTreino.java), [`FichaTreino.java`](src/academia/FichaTreino.java) e o diagrama no [`README.md`](README.md).

### 0:00–0:20 — Apresentação

> “Olá, eu sou **[nome]**. Vou explicar as classes Wrapper usadas nos exercícios, o tratamento de valores nulos e a classe interna que auxilia o cálculo da ficha.”

### 0:20–1:35 — Classes Wrapper, boxing e unboxing

Na tela, mostre os atributos e o construtor de `ExercicioTreino`.

> “Séries e repetições são `Integer`, e a carga opcional é `Double`. Quando os valores primitivos do menu são passados ao construtor, ocorre autoboxing. No cálculo, depois de conferir que os valores existem, eles são usados na multiplicação e convertidos automaticamente para primitivos: isso demonstra unboxing.”

> “Séries e repetições são obrigatórias. Antes de guardar o exercício, `FichaTreino.adicionarExercicio` verifica se o exercício, as séries e as repetições são válidos. A carga pode ser `null`, porque isso representa uma informação não fornecida; a ficha verifica esse caso antes de exibir o valor.”

Explique a escolha: os Wrapper tornam possível representar a carga opcional com `null`; séries e repetições são validadas antes do cálculo; os totais usam `long` para comportar resultados maiores.

### 1:35–2:55 — Classe interna `FichaTreino.ResumoTreino`

Mostre `ResumoTreino` dentro de `FichaTreino`.

> “Aqui está a classe interna `ResumoTreino`, declarada dentro de `FichaTreino`. Ela não é uma entidade independente: existe para calcular os totais daquela ficha e acessa seus exercícios diretamente. Mantê-la privada encapsula essa estrutura auxiliar.”

> “Uma classe interna comum mantém uma referência implícita à instância externa. Uma classe aninhada `static` não mantém essa referência e precisaria receber explicitamente os dados necessários. Aqui escolhemos a classe interna comum pela relação direta com a instância da ficha.”

### 2:55–3:30 — Transição

> “Agora que vimos o cálculo e os dados envolvidos, vamos acompanhar esses valores passo a passo usando o Debug.”

---

## Integrante 4 — Investigação com Debug

**Duração: 4 min**  
**Arquivos:** [`ExercicioTreino.java`](src/academia/ExercicioTreino.java) e [`FichaTreino.java`](src/academia/FichaTreino.java).

### 0:00–0:20 — Apresentação

> “Olá, eu sou **[nome]**. Vou demonstrar a investigação do problema de overflow no depurador e como confirmamos o resultado corrigido.”

### 0:20–0:45 — Preparação do depurador

Antes de iniciar o programa em Debug, coloque breakpoints:

1. Em `ExercicioTreino.calcularTotalRepeticoes()`.
2. No cálculo do acumulador dentro de `FichaTreino.ResumoTreino`.

Inicie `Main` em Debug e deixe o menu aberto.

### 0:45–2:00 — Reproduzir o cenário

No menu:

1. Selecione **8 — Criar ficha de treino**.
2. Escolha um aluno sem ficha de teste, por exemplo, Lucca.
3. Escolha um exercício, informe **50.000 séries** e **50.000 repetições**.
4. Deixe a carga em branco e conclua a ficha.

> “O cenário foi escolhido porque a multiplicação de dois valores de 50.000 ultrapassa o limite de `int`. Na versão anterior, isso podia produzir um total negativo. Agora vamos observar os valores durante a execução.”

### 2:00–3:30 — Inspecionar e usar os comandos

Quando o depurador pausar, mostre `series`, `repeticoes` e o resultado do cálculo.

- Use **Step Into** para entrar no cálculo do resumo da ficha.
- Use **Step Over** para avançar pela multiplicação e pelo acumulador.
- Use **Step Out** para retornar ao método que chamou o cálculo.

> “As variáveis mostram 50.000 séries e 50.000 repetições. O resultado calculado agora é 2.500.000.000. Também verificamos o caminho da carga opcional em branco: `cargaKg` permanece `null` e a exibição trata esse caso sem fazer unboxing.”

### 3:30–4:00 — Evidências e transição

Guarde duas capturas reais: uma pausa com as variáveis visíveis e outra com o resultado final da ficha.

> “A investigação confirmou a causa, acompanhou os valores e verificou a correção. Para fechar, vamos apresentar outras refatorações e o diagrama atualizado.”

---

## Integrante 5 — Refatoração e boas práticas (Clean Code), UML e conclusão

**Duração: 4 min**  
**Arquivos:** [`Main.java`](src/academia/Main.java), [`FichaTreino.java`](src/academia/FichaTreino.java) e [`README.md`](README.md).

### 0:00–0:20 — Apresentação

> “Olá, eu sou **[nome]**. Vou apresentar outras melhorias de organização feitas no projeto, relacioná-las ao Clean Code e mostrar o diagrama atualizado.”

### 0:20–2:40 — Refatoração e boas práticas: três exemplos

Mostre os trechos correspondentes e explique problema, mudança e benefício:

1. **Listagem de pessoas (`Main.listarPessoas`):** antes, a listagem de alunos e professores repetia blocos de lógica. Agora, um fluxo comum trabalha com `Pessoa[]` e escolhe a quantidade e o título apropriados. Isso reduz duplicação.
2. **Exercícios repetidos (`FichaTreino.contemExercicio`):** antes, `Main` mantinha uma busca própria enquanto a ficha também precisava impedir duplicatas. Agora, a regra fica junto à responsabilidade de gerenciar a ficha e pode ser reutilizada por `adicionarExercicio`.
3. **Validação (`Main`):** `converterInteiro` e `converterCarga` têm responsabilidades separadas e validam cada tipo de entrada. Isso evita duplicar a validação e deixa mais claro onde cada regra é aplicada.

> “Essas mudanças deixam cada responsabilidade mais clara, diminuem duplicação e facilitam a manutenção sem alterar o propósito do sistema.”

### 2:40–3:30 — Diagrama e conclusão

Mostre o diagrama de classes atualizado no README.

> “O diagrama inclui os Wrapper `Integer` e `Double`, a associação de `ExercicioTreino` com `Exercicio`, a composição da ficha e a estrutura auxiliar interna `ResumoTreino`.”

> “Com as alterações apresentadas, preservamos o sistema original, corrigimos o cálculo para valores maiores, tratamos dados opcionais, usamos o Debug para verificar o comportamento e refatoramos trechos para melhorar a organização.”

### 3:30–4:00 — Encerramento

> “Agradecemos pela atenção. Todos os integrantes participaram do desenvolvimento e explicaram sua contribuição. O vídeo e as evidências de depuração estão disponíveis para avaliação.”

---

## Checklist final de gravação

- [ ] Cada integrante diz seu nome e descreve sua contribuição.
- [ ] Todos aparecem no vídeo; usar câmera sobre a captura de tela ou uma apresentação visual breve.
- [ ] Cada integrante fala por pelo menos 3 minutos; duração total entre 15 e 20 minutos.
- [ ] O menu e a execução do sistema são mostrados.
- [ ] As classes Wrapper, boxing, unboxing e o tratamento de `null` são demonstrados.
- [ ] A classe interna e sua relação com `FichaTreino` são explicadas.
- [ ] O Debug é executado de verdade, com Step Into, Step Over, Step Out e inspeção de variáveis.
- [ ] Duas capturas reais do Debug são guardadas.
- [ ] São explicadas pelo menos três refatorações, com problema, mudança e benefício.
- [ ] O diagrama UML atualizado é mostrado.
- [ ] O vídeo final tem duração de 15 a 20 minutos e o link está acessível para avaliação.
