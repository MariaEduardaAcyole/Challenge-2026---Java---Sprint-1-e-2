package ic;

import ic.relatorio.FormatUtil;

// Responsavel por desenhar o menu no console.
// Separada do MenuConsole para isolar "o que faz" de "como aparece".
public final class MenuView {

    private MenuView() {
    }

    // Imprime o cabecalho do programa.
    public static void cabecalho() {
        System.out.println(FormatUtil.LINHA);
        System.out.println("  CHALLENGE FIAP x TOTVS - "
                + "INTELIGENCIA CONVERSACIONAL");
        System.out.println(FormatUtil.LINHA);
    }

    // Imprime as opcoes do menu.
    public static void opcoes() {
        System.out.println("\nEscolha uma opcao:");
        System.out.println("  1 - Processar o CSV de reunioes (consolidado)");
        System.out.println("  2 - Analisar transcricao de exemplo");
        System.out.println("  3 - Processar um CSV de outro caminho");
        System.out.println("  4 - Digitar / colar uma transcricao");
        System.out.println("  0 - Sair");
        System.out.print("> ");
    }
}

