package ic.analyzer.regras;

import ic.model.ResultadoAnalise;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Regra 5 - Extracao de orcamento.
// Usa expressao regular para achar valores em reais.
// Reconhece "R$ 50 mil", "R$ 50.000" e "R$ 50.000,00".
public class RegraOrcamento {

    private static final Pattern PADRAO = Pattern.compile(
            "r\\$\\s*([\\d.,]+)\\s*(mil)?", Pattern.CASE_INSENSITIVE);

    public void aplicar(String original, ResultadoAnalise resultado) {
        Matcher correspondencia = PADRAO.matcher(original);
        if (!correspondencia.find()) {
            return;
        }
        String numero = correspondencia.group(1).replace(".", "").replace(",", ".");
        try {
            double valor = Double.parseDouble(numero);
            if (correspondencia.group(2) != null) {   // havia a palavra "mil"
                valor *= 1000;
            }
            resultado.setOrcamentoDetectado(valor);
        } catch (NumberFormatException erro) {
            // valor mal formatado: ignora.
        }
    }
}

