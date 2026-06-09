package ic.relatorio;

import ic.analyzer.PrioridadeComercial;
import ic.model.NivelRisco;
import ic.model.Reuniao;

import java.util.List;
import java.util.Map;

// Monta cada secao do relatorio consolidado.
// Separada do RelatorioLote para manter as classes pequenas e focadas.
public class SecoesRelatorio {

    // Secao: distribuicao do risco de churn.
    public void risco(StringBuilder texto, EstatisticasLote estatisticas) {
        Map<NivelRisco, Integer> risco = estatisticas.contarPorRisco();
        texto.append(">> RISCO DE CHURN\n");
        linha(texto, "ALTO", risco.get(NivelRisco.ALTO));
        linha(texto, "MEDIO", risco.get(NivelRisco.MEDIO));
        linha(texto, "BAIXO", risco.get(NivelRisco.BAIXO));
        texto.append("\n");
    }

    // Secao: satisfacao (NPS).
    public void nps(StringBuilder texto, EstatisticasLote estatisticas) {
        Map<String, Integer> nps = estatisticas.contarPorNps();
        texto.append(">> SATISFACAO (NPS)\n");
        texto.append("   Nota media: ")
                .append(String.format("%.1f", estatisticas.mediaNps())).append("\n");
        linha(texto, "Promotores", nps.getOrDefault("Promotor", 0));
        linha(texto, "Neutros", nps.getOrDefault("Neutro", 0));
        linha(texto, "Detratores", nps.getOrDefault("Detrator", 0));
        texto.append("\n");
    }

    // Secao: risco alto por segmento de mercado.
    public void segmento(StringBuilder texto, EstatisticasLote estatisticas) {
        texto.append(">> RISCO ALTO POR SEGMENTO\n");
        for (Map.Entry<String, int[]> entrada :
                estatisticas.riscoAltoPorSegmento().entrySet()) {
            int total = entrada.getValue()[0];
            int risco = entrada.getValue()[1];
            texto.append("   ").append(FormatUtil.padDireita(entrada.getKey(), 14))
                    .append(": ").append(risco).append(" de ").append(total)
                    .append(" (").append(String.format("%.0f",
                            FormatUtil.percentual(risco, total)))
                    .append("%)\n");
        }
        texto.append("\n");
    }

    // Secao: top 10 reunioes para acao imediata.
    public void dezPrincipais(StringBuilder texto, EstatisticasLote estatisticas) {
        texto.append(">> TOP 10 REUNIOES PARA ACAO IMEDIATA\n");
        List<AnaliseReuniao> ordenado = estatisticas.ordenarPorPrioridade();
        int limite = Math.min(10, ordenado.size());
        for (int indice = 0; indice < limite; indice++) {
            texto.append("   ").append(indice + 1).append(". ")
                    .append(linhaPrincipal(ordenado.get(indice))).append("\n");
        }
        texto.append("\n");
    }

    // Secao: recomendacao executiva para a primeira acao comercial.
    public void recomendacaoExecutiva(StringBuilder texto,
                                      EstatisticasLote estatisticas) {
        List<AnaliseReuniao> ordenado = estatisticas.ordenarPorPrioridade();
        if (ordenado.isEmpty()) {
            return;
        }
        AnaliseReuniao item = ordenado.get(0);
        texto.append(">> RECOMENDACAO EXECUTIVA\n");
        texto.append("   Priorizar reuniao ")
                .append(item.getReuniao().getIdReuniao()).append(".\n");
        texto.append("   Acao: ").append(PrioridadeComercial
                .recomendacao(item.getAnalise())).append("\n\n");
    }

    // Adiciona uma linha simples "rotulo: valor".
    private void linha(StringBuilder texto, String rotulo, int valor) {
        texto.append("   ").append(FormatUtil.padDireita(rotulo, 10))
                .append(": ").append(valor).append("\n");
    }

    // Formata uma linha do top 10: id, segmento, risco e NPS.
    private String linhaPrincipal(AnaliseReuniao item) {
        Reuniao reuniao = item.getReuniao();
        String risco = item.getAnalise().getNivelRisco().getRotulo();
        return "Reuniao " + reuniao.getIdReuniao() + " | "
                + FormatUtil.padDireita(reuniao.getSegmento(), 12)
                + " | Risco: " + FormatUtil.padDireita(risco, 6)
                + " | Pontuacao: " + PrioridadeComercial.pontuacao(item.getAnalise())
                + " | NPS: " + reuniao.getNotaNps();
    }
}

