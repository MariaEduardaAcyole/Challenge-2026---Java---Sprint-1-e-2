package ic.relatorio;

import ic.analyzer.PrioridadeComercial;
import ic.model.NivelRisco;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Calcula os numeros agregados de um lote de reunioes analisadas.
// Separada da formatacao: aqui so se faz conta, nao se monta texto.
public class EstatisticasLote {

    private final List<AnaliseReuniao> itens;

    public EstatisticasLote(List<AnaliseReuniao> itens) {
        this.itens = itens;
    }

    public int getTotal() {
        return itens.size();
    }

    // Conta quantas reunioes ha em cada nivel de risco.
    public Map<NivelRisco, Integer> contarPorRisco() {
        Map<NivelRisco, Integer> mapa = new LinkedHashMap<>();
        for (NivelRisco nivel : NivelRisco.values()) {
            mapa.put(nivel, 0);
        }
        for (AnaliseReuniao item : itens) {
            NivelRisco nivel = item.getAnalise().getNivelRisco();
            mapa.merge(nivel, 1, Integer::sum);
        }
        return mapa;
    }

    // Conta quantas reunioes ha em cada classificacao de NPS.
    public Map<String, Integer> contarPorNps() {
        Map<String, Integer> mapa = new LinkedHashMap<>();
        for (AnaliseReuniao item : itens) {
            mapa.merge(item.getReuniao().getClassificacaoNps(), 1, Integer::sum);
        }
        return mapa;
    }

    // Calcula a nota media de NPS.
    public double mediaNps() {
        if (itens.isEmpty()) {
            return 0.0;
        }
        long soma = 0;
        for (AnaliseReuniao item : itens) {
            soma += item.getReuniao().getNotaNps();
        }
        return (double) soma / itens.size();
    }

    // Para cada segmento, devolve [total, quantos de risco alto].
    public Map<String, int[]> riscoAltoPorSegmento() {
        Map<String, int[]> mapa = new LinkedHashMap<>();
        for (AnaliseReuniao item : itens) {
            String segmento = item.getReuniao().getSegmento();
            int[] dados = mapa.computeIfAbsent(segmento, chave -> new int[2]);
            dados[0]++;
            if (item.getAnalise().getNivelRisco() == NivelRisco.ALTO) {
                dados[1]++;
            }
        }
        return mapa;
    }

    // Lista as reunioes ordenadas por prioridade de acao
    // (maior risco e menor NPS primeiro).
    public List<AnaliseReuniao> ordenarPorPrioridade() {
        List<AnaliseReuniao> ordenado = new ArrayList<>(itens);
        ordenado.sort(Comparator
                .comparingInt((AnaliseReuniao item) ->
                        PrioridadeComercial.pontuacao(item.getAnalise()))
                .reversed()
                .thenComparingInt(item -> item.getReuniao().getNotaNps()));
        return ordenado;
    }
}

