package ic.analyzer;

import ic.model.NivelRisco;
import ic.model.ResultadoAnalise;
import ic.model.Sentimento;

// Converte a analise tecnica em prioridade comercial acionavel.
public final class PrioridadeComercial {

    private PrioridadeComercial() {
    }

    public static int pontuacao(ResultadoAnalise resultado) {
        int pontuacao = risco(resultado) + sinais(resultado) + contexto(resultado);
        return Math.min(100, pontuacao);
    }

    public static String nivel(ResultadoAnalise resultado) {
        int pontuacao = pontuacao(resultado);
        if (pontuacao >= 70) {
            return "ALTA";
        }
        if (pontuacao >= 40) {
            return "MEDIA";
        }
        return "BAIXA";
    }

    public static String recomendacao(ResultadoAnalise resultado) {
        if (!resultado.getConcorrentesMencionados().isEmpty()
                && !resultado.getProdutosOportunidade().isEmpty()) {
            return "Acionar especialista do produto em ate 24h.";
        }
        if (resultado.getOrcamentoDetectado() != null) {
            return "Preparar proposta comercial com ROI claro.";
        }
        if (!resultado.getSinaisDeRisco().isEmpty()) {
            return "Abrir plano de retencao com CS e vendedor.";
        }
        if (!resultado.getSinaisDeVenda().isEmpty()) {
            return "Qualificar oportunidade e agendar proximo passo.";
        }
        return "Manter acompanhamento e enriquecer dados da conta.";
    }

    public static String motivo(ResultadoAnalise resultado) {
        if (!resultado.getConcorrentesMencionados().isEmpty()) {
            return "Cliente citou concorrente e exige resposta rapida.";
        }
        if (resultado.getOrcamentoDetectado() != null) {
            return "Ha valor financeiro citado na conversa.";
        }
        if (resultado.getNivelRisco() == NivelRisco.ALTO) {
            return "Risco alto identificado na transcricao ou no NPS.";
        }
        if (!resultado.getProdutosOportunidade().isEmpty()) {
            return "Ha produto TOTVS com potencial de venda.";
        }
        return "Sinais comerciais ainda fracos ou incompletos.";
    }

    private static int risco(ResultadoAnalise resultado) {
        if (resultado.getNivelRisco() == NivelRisco.ALTO) {
            return 40;
        }
        return resultado.getNivelRisco() == NivelRisco.MEDIO ? 20 : 0;
    }

    private static int sinais(ResultadoAnalise resultado) {
        int pontuacao = Math.min(15, resultado.getSinaisDeVenda().size() * 5);
        pontuacao += Math.min(15, resultado.getSinaisDeRisco().size() * 5);
        pontuacao += resultado.getConcorrentesMencionados().isEmpty() ? 0 : 20;
        pontuacao += resultado.getOrcamentoDetectado() == null ? 0 : 15;
        return pontuacao;
    }

    private static int contexto(ResultadoAnalise resultado) {
        int pontuacao = resultado.getProdutosOportunidade().isEmpty() ? 0 : 10;
        if (resultado.getSentimento() == Sentimento.NEGATIVO) {
            pontuacao += 10;
        } else if (resultado.getSentimento() == Sentimento.MISTO) {
            pontuacao += 5;
        }
        return pontuacao;
    }
}
