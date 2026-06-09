package ic.analyzer.regras;

import ic.analyzer.TextoUtil;
import ic.model.NivelRisco;
import ic.model.ResultadoAnalise;
import ic.model.Sentimento;

// Regra 9 - Risco de churn (definicao pelo texto e ajuste pelo NPS).
public class RegraRisco {

    // Define o risco pelo texto: ALTO se ha concorrente ou cancelamento;
    // MEDIO se ha sinais de risco; BAIXO caso contrario.
    public void definirPeloTexto(ResultadoAnalise resultado) {
        boolean temConcorrente = !resultado.getConcorrentesMencionados().isEmpty();
        boolean temCancelamento = resultado.getSinaisDeRisco().stream()
                .map(TextoUtil::normalizar)
                .anyMatch(f -> f.contains("cancelar") || f.contains("cancelamento"));

        if (temConcorrente || temCancelamento) {
            resultado.setNivelRisco(NivelRisco.ALTO);
        } else if (!resultado.getSinaisDeRisco().isEmpty()) {
            resultado.setNivelRisco(NivelRisco.MEDIO);
        } else {
            resultado.setNivelRisco(NivelRisco.BAIXO);
        }
    }

    // Cruza a analise do texto com o NPS (indicador de qualidade).
    // Deve ser chamado ANTES de ajustarComNps.
    public void avaliarCoerencia(ResultadoAnalise resultado, int notaNps) {
        boolean textoRuim = resultado.getNivelRisco() == NivelRisco.ALTO
                || resultado.getSentimento() == Sentimento.NEGATIVO;
        boolean textoBom = resultado.getNivelRisco() == NivelRisco.BAIXO
                && resultado.getSentimento() == Sentimento.POSITIVO;
        boolean npsBaixo = notaNps <= 6;
        boolean npsAlto = notaNps >= 9;

        if ((textoRuim && npsBaixo) || (textoBom && npsAlto)) {
            resultado.setCoerenciaComNps("Coerente (texto e NPS concordam)");
        } else if ((textoRuim && npsAlto) || (textoBom && npsBaixo)) {
            resultado.setCoerenciaComNps("Divergente (revisar transcricao)");
        } else {
            resultado.setCoerenciaComNps("Parcial (sinais misturados)");
        }
    }

    // Ajusta o risco com o NPS: detrator vira ALTO, neutro vira MEDIO.
    // O NPS so pode AUMENTAR o risco do texto, nunca reduzir.
    public void ajustarComNps(ResultadoAnalise resultado, int notaNps) {
        NivelRisco riscoNps;
        if (notaNps <= 6) {
            riscoNps = NivelRisco.ALTO;
        } else if (notaNps <= 8) {
            riscoNps = NivelRisco.MEDIO;
        } else {
            riscoNps = NivelRisco.BAIXO;
        }
        if (prioridade(riscoNps) < prioridade(resultado.getNivelRisco())) {
            resultado.setNivelRisco(riscoNps);
        }
    }

    // Ordem dos niveis: ALTO=0 (pior), MEDIO=1, BAIXO=2.
    private int prioridade(NivelRisco nivel) {
        switch (nivel) {
            case ALTO: return 0;
            case MEDIO: return 1;
            default: return 2;
        }
    }
}

