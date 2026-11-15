Evolução do Sistema Orientado a Objetos em Java, desenvolvido na Unidade 1

1. Objetivo
Dar continuidade ao projeto desenvolvido na Unidade I, ampliando suas funcionalidades e aprimorando sua arquitetura por meio dos conceitos de Programação Orientada a Objetos estudados na Unidade II. Nesta etapa, cada equipe deverá evoluir o sistema anteriormente desenvolvido, aplicando os seguintes conceitos:
-Herança;
-Classes abstratas;
-Interfaces;
-Polimorfismo;
-Recursividade.

O objetivo é demonstrar como esses recursos podem ser utilizados para representar melhor os elementos do domínio do problema, evitar duplicação de código, estabelecer contratos de implementação e tornar o sistema mais flexível e extensível.

Importante: Não se trata de desenvolver um novo sistema. Cada equipe deverá utilizar como ponto de partida o projeto da Unidade I, preservando suas funcionalidades e ampliando sua estrutura.

2. Evolução do sistema
Cada grupo deverá analisar o sistema desenvolvido na Unidade I e identificar oportunidades de evolução. A implementação deverá contemplar obrigatoriamente os requisitos apresentados a seguir.

2.1. Herança e classes abstratas
O sistema deverá possuir pelo menos uma hierarquia de classes utilizando herança. Uma das classes dessa hierarquia deverá ser abstrata, contendo atributos e/ou métodos comuns às suas subclasses. A classe abstrata deverá representar uma generalização de elementos do domínio do sistema.

Exemplo: 
Em um sistema de academia, poderíamos ter uma classe abstrata Pessoa, especializada nas classes Aluno e Professor.

public abstract class Pessoa {
    private String nome;
    private String cpf;
    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }
    public abstract String getDescricao();
}

As subclasses deverão herdar os atributos e comportamentos da classe abstrata, implementando os métodos abstratos quando necessário.

2.2. Interfaces
O sistema deverá possuir pelo menos uma interface, representando um contrato de comportamento que poderá ser implementado por diferentes classes. A interface deverá apresentar uma aplicação coerente com o domínio do sistema.

Exemplo:
Em um sistema de restaurante, poderíamos definir uma interface Calculavel, estabelecendo um contrato para objetos capazes de calcular seus valores.

public interface Calculavel {
    double calcularValor();
}

Classes como Pedido e Produto poderiam implementar essa interface, cada uma realizando o cálculo de acordo com suas próprias características.

2.3. Polimorfismo
O sistema deverá demonstrar a utilização de polimorfismo por meio de referências de uma superclasse ou interface que possam armazenar objetos de diferentes subclasses ou implementações. Deverá existir pelo menos uma situação em que um método seja executado de maneira diferente dependendo do tipo concreto do objeto.

Exemplo:
Pessoa pessoa1 = new Aluno("João", "123");
Pessoa pessoa2 = new Professor("Maria", "456");
IO.println(pessoa1.getDescricao());
IO.println(pessoa2.getDescricao());

Embora as duas variáveis sejam do tipo Pessoa, cada objeto executará sua própria implementação de getDescricao().

Atenção: Não será considerado suficiente utilizar apenas o operador instanceof ou estruturas condicionais para identificar o tipo do objeto. A equipe deverá demonstrar efetivamente o despacho dinâmico de métodos.

2.4. Recursividade
O sistema deverá apresentar pelo menos um método recursivo com aplicação coerente ao domínio do problema. A implementação deverá demonstrar:
-Uma condição de parada;
-Uma chamada recursiva;

Uma solução para um problema que possa ser naturalmente decomposto em subproblemas menores. A recursividade deverá ser utilizada em uma funcionalidade real do sistema, e não apenas em um exemplo isolado sem relação com o domínio. A equipe deverá explicar durante a apresentação como funciona a recursão implementada.

3. Requisitos específicos por grupo
Cada equipe deverá implementar os requisitos correspondentes ao seu sistema, além dos requisitos gerais da seção anterior.

GRUPO A – Sistema de Gestão de Academia
O sistema deverá evoluir para contemplar diferentes categorias de pessoas, atividades físicas e exercícios.

Sugestões de classes e hierarquias:
-Pessoa (abstrata)
-Aluno
-Professor
-Exercicio (abstrata)
-ExercicioMusculacao
-ExercicioAerobico
-FichaTreino
-Treino
-Academia

Requisitos específicos:
-Implementar a hierarquia de pessoas, diferenciando alunos e professores.
-Criar uma classe abstrata Exercicio, contendo atributos e comportamentos comuns aos exercícios.
-Criar pelo menos duas especializações de exercícios, cada uma com características e comportamentos próprios.
-Implementar uma interface Executavel, que estabeleça um contrato para representar atividades que podem ser executadas durante um treino.
-Utilizar polimorfismo para executar ou apresentar diferentes tipos de exercícios sem precisar identificar previamente sua classe concreta.
-Implementar um método recursivo para calcular a quantidade total de séries ou repetições de uma ficha de treino, percorrendo seus exercícios.

4. Requisitos gerais
Independentemente do sistema escolhido, todos os grupos deverão atender aos seguintes requisitos:

4.1. Preservação e evolução do projeto
O projeto da Unidade I deverá ser utilizado como ponto de partida. As funcionalidades anteriormente implementadas deverão ser preservadas, podendo ser aprimoradas quando necessário.

4.2. Herança
Implementar pelo menos uma hierarquia de classes com utilização adequada de herança.

4.3. Classes abstratas
Implementar pelo menos uma classe abstrata, contendo atributos e/ou métodos comuns às suas especializações.

4.4. Interfaces
Implementar pelo menos uma interface, contendo métodos que deverão ser implementados pelas classes concretas.

4.5. Polimorfismo
Demonstrar o uso de referências de superclasses ou interfaces para manipular objetos de diferentes classes concretas.

4.6. Recursividade
Implementar pelo menos um método recursivo relacionado a uma funcionalidade real do sistema.

4.7. Organização do código
Manter a organização do projeto em pacotes, com separação adequada das responsabilidades das classes.

5. Artefatos - Cada grupo deverá entregar:

A. Código-fonte: O projeto completo em Java, contendo todas as classes desenvolvidas e as funcionalidades implementadas nas duas unidades.

B. Diagrama de Classes UML - Apresentar o diagrama atualizado, contemplando:
-Classes concretas e abstratas;
-Atributos e métodos principais;
-Interfaces;
-Relacionamentos entre as classes;
-Generalização e especialização (herança);
-Realização (implementação de interfaces);
-Cardinalidades e tipos de relacionamentos, quando aplicáveis.

C. Documentação - Um documento breve contendo:
-Descrição do sistema;
-Funcionalidades implementadas;
-Descrição das classes abstratas;
-Descrição das hierarquias de herança;
-Descrição das interfaces e suas implementações;
-Exemplos de utilização de polimorfismo;
-Explicação do método recursivo implementado;
-Dificuldades encontradas durante o desenvolvimento.