package ic.analyzer.regras;

import ic.analyzer.TextoUtil;
import ic.catalogo.CatalogoGatilhos;
import ic.model.ResultadoAnalise;
import ic.model.Sentimento;

// Regra 7 - Calculo de sentimento.
// Conta palavras positivas e negativas. Se aparecem os dois lados,
// o sentimento e MISTO.
public class RegraSentimento {

    public void aplicar(String textoNormalizado, ResultadoAnalise resultado) {
        int positivas = TextoUtil.contarOcorrencias(
                textoNormalizado, CatalogoGatilhos.PALAVRAS_POSITIVAS);
        int negativas = TextoUtil.contarOcorrencias(
                textoNormalizado, CatalogoGatilhos.PALAVRAS_NEGATIVAS);

        resultado.setSentimento(decidir(positivas, negativas));
    }

    // Decide o sentimento a partir da contagem de palavras.
    private Sentimento decidir(int positivas, int negativas) {
        if (positivas > 0 && negativas > 0) {
            return Sentimento.MISTO;
        } else if (positivas > negativas) {
            return Sentimento.POSITIVO;
        } else if (negativas > positivas) {
            return Sentimento.NEGATIVO;
        }
        return Sentimento.NEUTRO;
    }
}

