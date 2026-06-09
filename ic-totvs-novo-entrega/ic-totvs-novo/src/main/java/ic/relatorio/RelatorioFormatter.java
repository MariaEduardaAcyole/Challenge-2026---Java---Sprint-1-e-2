package ic.relatorio;

import ic.analyzer.PrioridadeComercial;
import ic.model.ResultadoAnalise;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

// Formata o resultado da analise de UMA transcricao para o console.
public final class RelatorioFormatter {

    private RelatorioFormatter() {
    }

    // Monta o relatorio individual como texto pronto para imprimir.
    public static String formatar(ResultadoAnalise resultado) {
        StringBuilder texto = new StringBuilder();
        texto.append(FormatUtil.LINHA).append("\n");
        texto.append("   RELATORIO DE INTELIGENCIA CONVERSACIONAL\n");
        texto.append(FormatUtil.LINHA).append("\n\n");

        texto.append(">> ECOSSISTEMA TOTVS\n");
        texto.append("   Produtos em uso : ")
                .append(lista(resultado.getProdutosAtuais())).append("\n");
        texto.append("   Oportunidades   : ")
                .append(lista(resultado.getProdutosOportunidade())).append("\n\n");

        texto.append(">> RISCO DE CHURN\n");
        texto.append("   Nivel: ").append(resultado.getNivelRisco().getRotulo())
                .append(" - ").append(resultado.getNivelRisco().getExplicacao())
                .append("\n");
        texto.append("   Concorrentes: ")
                .append(lista(resultado.getConcorrentesMencionados())).append("\n\n");

        adicionarFrases(texto, ">> SINAIS DE VENDA", resultado.getSinaisDeVenda());
        adicionarFrases(texto, ">> SINAIS DE RISCO", resultado.getSinaisDeRisco());

        texto.append(">> PERSONA\n   ").append(resultado.getPersona()).append("\n\n");
        texto.append(">> ORCAMENTO\n   ").append(formatarOrcamento(resultado)).append("\n\n");
        texto.append(">> SENTIMENTO\n   ")
                .append(resultado.getSentimento().getDescricao()).append("\n\n");
        texto.append(">> COERENCIA COM NPS\n   ")
                .append(resultado.getCoerenciaComNps()).append("\n\n");
        texto.append(">> RECOMENDACAO PARA O DIRETOR COMERCIAL\n");
        texto.append("   Prioridade: ").append(PrioridadeComercial.nivel(resultado))
                .append(" (pontuacao ").append(PrioridadeComercial.pontuacao(resultado))
                .append("/100)\n");
        texto.append("   Motivo: ").append(PrioridadeComercial.motivo(resultado))
                .append("\n");
        texto.append("   Acao: ").append(PrioridadeComercial.recomendacao(resultado))
                .append("\n\n");

        // Diferenciais do slide 16 do PDF.
        adicionarFrases(texto, ">> ELOGIOS", resultado.getElogios());
        adicionarFrases(texto, ">> RECLAMACOES", resultado.getReclamacoes());
        adicionarFrases(texto, ">> DUVIDAS DE JORNADA", resultado.getDuvidasJornada());
        texto.append(">> CLIENTE CONFIA NO VENDEDOR?\n   ")
                .append(resultado.isClienteConfia() ? "Sim" : "Sem sinais claros")
                .append("\n");

        texto.append(FormatUtil.LINHA).append("\n");
        return texto.toString();
    }

    // Adiciona uma secao com uma lista de frases.
    private static void adicionarFrases(StringBuilder texto, String titulo,
                                        List<String> frases) {
        texto.append(titulo).append("\n");
        if (frases.isEmpty()) {
            texto.append("   (nenhum detectado)\n\n");
            return;
        }
        for (String frase : frases) {
            texto.append("   - \"").append(frase).append("\"\n");
        }
        texto.append("\n");
    }

    // Formata o orcamento como moeda; ou um texto padrao se nao houver.
    private static String formatarOrcamento(ResultadoAnalise resultado) {
        if (resultado.getOrcamentoDetectado() == null) {
            return "Nenhum valor mencionado.";
        }
        NumberFormat moeda =
                NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return moeda.format(resultado.getOrcamentoDetectado()).replace('\u00A0', ' ');
    }

    // Junta a lista por virgulas, ou devolve um padrao se vazia.
    private static String lista(List<String> itens) {
        if (itens == null || itens.isEmpty()) {
            return "(nenhum)";
        }
        return String.join(", ", itens);
    }
}

