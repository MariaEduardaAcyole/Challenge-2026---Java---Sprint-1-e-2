package ic.relatorio;

import ic.analyzer.AnalisadorTranscricao;
import ic.model.Reuniao;
import ic.model.ResultadoAnalise;

import java.util.ArrayList;
import java.util.List;

// Processa o lote de reunioes e monta o relatorio consolidado.
// Orquestrador: o calculo fica em EstatisticasLote e a formatacao
// de cada secao fica em SecoesRelatorio.
public class RelatorioLote {

    private final SecoesRelatorio secoes = new SecoesRelatorio();

    // Analisa todas as reunioes e devolve o relatorio como texto.
    public String processar(List<Reuniao> reunioes) {
        List<AnaliseReuniao> itens = analisarTodas(reunioes);
        EstatisticasLote estatisticas = new EstatisticasLote(itens);

        StringBuilder texto = new StringBuilder();
        texto.append(FormatUtil.LINHA).append("\n");
        texto.append("   RELATORIO CONSOLIDADO - ").append(estatisticas.getTotal())
                .append(" REUNIOES\n");
        texto.append(FormatUtil.LINHA).append("\n\n");

        secoes.risco(texto, estatisticas);
        secoes.nps(texto, estatisticas);
        secoes.segmento(texto, estatisticas);
        secoes.dezPrincipais(texto, estatisticas);
        secoes.recomendacaoExecutiva(texto, estatisticas);

        texto.append(FormatUtil.LINHA).append("\n");
        return texto.toString();
    }

    // Analisa cada reuniao e cruza com o NPS, na ordem correta.
    private List<AnaliseReuniao> analisarTodas(List<Reuniao> reunioes) {
        AnalisadorTranscricao analisador = new AnalisadorTranscricao();
        List<AnaliseReuniao> itens = new ArrayList<>();
        for (Reuniao reuniao : reunioes) {
            ResultadoAnalise analise = analisador.analisar(reuniao.getTranscricao());
            // coerencia ANTES do ajuste, senao o risco ja vem do NPS.
            analisador.avaliarCoerenciaComNps(analise, reuniao.getNotaNps());
            analisador.ajustarRiscoComNps(analise, reuniao.getNotaNps());
            itens.add(new AnaliseReuniao(reuniao, analise));
        }
        return itens;
    }
}

