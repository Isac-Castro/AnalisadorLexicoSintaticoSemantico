# LexiCode — Analisador Léxico, Sintático e Semântico

O **LexiCode** é um projeto acadêmico desenvolvido em Java que implementa um analisador léxico, sintático e semântico para uma linguagem de programação simplificada.

O projeto tem como objetivo aplicar conceitos de linguagens formais, gramáticas livres de contexto e construção de compiladores, demonstrando como um código-fonte pode ser analisado e verificado.

## Funcionalidades

- **Análise léxica:** identificação de palavras reservadas, identificadores, números, operadores e delimitadores.
- **Análise sintática:** verificação da estrutura dos comandos com base em uma gramática livre de contexto.
- **Árvore sintática:** construção e exibição da estrutura hierárquica do programa.
- **Tabela de símbolos:** armazenamento das variáveis declaradas, seus tipos e respectivos escopos.
- **Análise semântica:** identificação de erros relacionados às declarações, tipos de dados e utilização de variáveis.
- **Mensagens de erro:** identificação de problemas léxicos, sintáticos e semânticos.

## Tecnologias utilizadas

- **Java:** linguagem utilizada no desenvolvimento do projeto.
- **JFlex 1.9.1:** ferramenta utilizada para gerar o analisador léxico.
- **Java CUP 11b:** ferramenta utilizada para gerar o analisador sintático.
- **Visual Studio Code:** ambiente utilizado durante o desenvolvimento.

## Linguagem desenvolvida

O analisador reconhece uma linguagem simplificada que possui os seguintes recursos:

| Categoria | Elementos |
|---|---|
| Tipos de dados | `int`, `bool` |
| Valores booleanos | `true`, `false` |
| Declarações | Declaração de variáveis |
| Atribuições | `=` |
| Operações aritméticas | `+`, `-`, `*`, `/` |
| Operações relacionais | `==`, `!=`, `>`, `<`, `>=`, `<=` |
| Operações lógicas | `&&`, `||`, `!` |
| Condicionais | `if`, `else` |
| Repetição | `while` |
| Saída | `print()` |
| Blocos | `{ }` |
| Comentários | `//` e `/* */` |

## Estrutura do projeto

```text
LexiCode/
│
├── lib/
│   ├── jflex-full-1.9.1.jar
│   ├── java-cup-11b.jar
│   └── java-cup-11b-runtime.jar
│
├── Main.java
├── ASTNode.java
├── SymbolTable.java
├── SemanticAnalyzer.java
│
├── calc.flex
├── calc.cup
│
├── run.bat
├── run.sh
├── cleanup.bat
└── cleanup.sh
```

### Principais arquivos

| Arquivo | Descrição |
|---|---|
| `Main.java` | Classe principal, responsável por receber o código e iniciar a análise. |
| `calc.flex` | Especificação das regras do analisador léxico. |
| `calc.cup` | Especificação da gramática e das regras do analisador sintático. |
| `ASTNode.java` | Representação dos nós da árvore sintática. |
| `SymbolTable.java` | Gerenciamento da tabela de símbolos e dos escopos. |
| `SemanticAnalyzer.java` | Implementação das verificações semânticas. |
| `run.bat` | Automatiza a geração, compilação e execução do projeto no Windows. |
| `run.sh` | Script de execução para Linux. |
| `cleanup.bat` e `cleanup.sh` | Removem arquivos gerados durante a compilação. |

## Como executar

### Pré-requisitos

Antes de executar o projeto, é necessário ter:

- Java JDK instalado.
- Java configurado nas variáveis de ambiente do sistema.
- As bibliotecas JFlex e Java CUP presentes na pasta `lib`.

### Windows

1. Clone ou baixe este repositório.
2. Abra a pasta do projeto.
3. Execute o arquivo `run.bat`.
4. Aguarde a geração e compilação dos analisadores.
5. Digite o código-fonte no terminal.
6. Digite `END` em uma linha separada para finalizar a entrada e iniciar a análise.

### Exemplo de entrada

```java
int idade;
bool aprovado;

idade = 20;
aprovado = true;

if (aprovado) {
    print(idade);
}
```

Para finalizar a entrada:

```text
END
```

O programa apresentará a árvore sintática, o resultado da análise semântica e a tabela de símbolos.

## Exemplos de verificações semânticas

O analisador identifica situações como:

**Variável não declarada**
```java
idade = 20;
```

**Tipos incompatíveis**
```java
int idade;
idade = true;
```

**Declaração duplicada**
```java
int idade;
int idade;
```

**Condição com tipo incorreto**
```java
if (10) {
    print(10);
}
```

## Testes realizados

Foram realizados testes com programas válidos e inválidos para verificar o funcionamento das diferentes etapas do analisador.

Os testes contemplaram:

- Reconhecimento de programas válidos.
- Utilização de variáveis não declaradas.
- Atribuições com tipos incompatíveis.
- Declarações duplicadas.
- Condições com tipos incorretos.
- Controle de escopos.
- Operações aritméticas, relacionais e lógicas.
- Identificação de caracteres inválidos.
- Identificação de erros sintáticos.

Os resultados demonstraram o funcionamento das principais funcionalidades implementadas.

## Objetivo acadêmico

Este projeto foi desenvolvido como atividade acadêmica, com o propósito de aplicar conhecimentos sobre:

- Linguagens formais.
- Gramáticas livres de contexto.
- Análise léxica.
- Análise sintática.
- Análise semântica.
- Árvores sintáticas.
- Tabelas de símbolos e controle de escopos.

## Autor

Projeto desenvolvido como atividade acadêmica na área de Linguagens Formais e Construção de Analisadores.