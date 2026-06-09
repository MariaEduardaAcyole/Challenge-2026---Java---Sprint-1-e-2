# Inteligência Conversacional - FIAP x TOTVS

Protótipo Java/Maven para análise de transcrições de reuniões comerciais. O

sistema processa conversas de vendas e extrai inteligência acionável por meio de
regras, indicando risco de churn, oportunidades, produtos citados, concorrentes,
orçamento, sentimento, persona, NPS e qualidade da conversa.

## Objetivo

A solução apoia times comerciais na leitura rápida de reuniões com clientes,
transformando transcrições em sinais objetivos para priorização de follow-up,
retenção e expansão de contas.

Entre os principais resultados gerados estão:

- Classificação de risco comercial e sugestão de ação.
- Identificação de oportunidades e gatilhos de negócio.
- Detecção de produtos TOTVS mencionados na conversa.
- Sinalização de concorrentes, orçamento e intenção de compra.
- Análise de sentimento, persona, NPS e proporção de fala.
- Consolidação de múltiplas reuniões em relatório textual.

## Requisitos

- Java 11 ou superior
- Maven 3.8 ou superior

## Como executar

Baixe o Maven - apache-maven-3.9.x-bin.zip

Na raiz do projeto, execute:

```bash
mvn compile
mvn exec:java
```

Para rodar os testes:

```bash
mvn test
```

Para rodar o projeto:
localize: src/main/java/ic/Main
execute o arquivo

O menu interativo oferece quatro fluxos:

1. Processar o CSV padrão em `src/main/resources/reunioes_transcricoes_mockado.csv`.
2. Analisar uma transcrição de exemplo.
3. Processar outro CSV informado pelo usuário.
4. Digitar ou colar uma transcrição avulsa.

Ao processar um CSV, o sistema gera o arquivo `relatorio-consolidado.txt` na
raiz do projeto. Esse arquivo é uma saída local de execução e fica ignorado pelo
Git.

## Entrada de dados

O arquivo CSV oficial de exemplo fica em:

```text
src/main/resources/reunioes_transcricoes_mockado.csv
```

Também é possível informar um caminho absoluto ou relativo pela opção 3 do menu.

## Estrutura do projeto

```text
ic-totvs-novo/
+-- pom.xml
+-- README.md
+-- src/
|   +-- main/
|   |   +-- java/ic/
|   |   |   +-- Main.java
|   |   |   +-- MenuConsole.java
|   |   |   +-- MenuView.java
|   |   |   +-- DadosExemplo.java
|   |   |   +-- analyzer/
|   |   |   +-- catalogo/
|   |   |   +-- csv/
|   |   |   +-- model/
|   |   |   `-- relatorio/
|   |   `-- resources/
|   |       `-- reunioes_transcricoes_mockado.csv
|   `-- test/java/ic/
|       +-- AnalisadorTranscricaoTest.java
|       +-- DiferenciaisTest.java
|       `-- LeitorReunioesTest.java
`-- target/
```

### Pacotes principais

- `ic`: ponto de entrada, menu de console e dados de demonstração.
- `ic.analyzer`: motor de análise, regras e priorização comercial.
- `ic.catalogo`: catálogos de produtos, gatilhos e diferenciais.
- `ic.csv`: localização, leitura e parsing de arquivos CSV.
- `ic.model`: modelos de domínio usados na análise.
- `ic.relatorio`: estatísticas, formatação e exportação dos relatórios.

## Aderência ao Challenge

| Requisito do PDF | Onde está na entrega |
| --- | --- |
| Identificação de oportunidades | `RegraGatilhos` e `RegraProdutos` |
| Sinalização de retenção/churn | `RegraGatilhos`, `RegraConcorrentes` e `RegraRisco` |
| Produtos TOTVS no diálogo | `CatalogoProdutos` e `RegraProdutos` |
| Concorrente Senior no exemplo | `RegraConcorrentes` |
| Orçamento de R$ 50 mil | `RegraOrcamento` |
| Persona | `RegraPersona` |
| Sentimento misto | `RegraSentimento` |
| Processamento em lote | `LeitorReunioes` e `RelatorioLote` |
| Indicadores de qualidade | NPS, coerência texto/NPS e proporção de fala |
| Diferenciais do slide 16 | `RegraFeedback`, `RegraDuvidas` e `RegraConfianca` |
| Motor de decisão comercial | `PrioridadeComercial`, pontuação 0-100 e ação sugerida |
| Entrega tangível | Exportação em `relatorio-consolidado.txt` |

## Testes

Os testes automatizados cobrem leitura de CSV, regras principais do analisador e
diferenciais exigidos no Challenge.

```bash
mvn test
```

## Observações

- O projeto usa apenas JUnit como dependência de teste.
- A análise é baseada em regras, sem dependência de serviços externos.
- O comando `mvn exec:java` executa a classe principal `ic.Main`.
