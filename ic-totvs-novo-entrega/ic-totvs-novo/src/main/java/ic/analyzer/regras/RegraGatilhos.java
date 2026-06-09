package ic.analyzer.regras;

import ic.analyzer.TextoUtil;
import ic.catalogo.CatalogoGatilhos;
import ic.model.ResultadoAnalise;

import java.util.List;

// Regras 3 e 4 - Oportunidades (gatilhos de venda) e Retencao
// (gatilhos de risco). Para cada gatilho encontrado, guarda a frase
// inteira onde ele aparece, dando contexto e nao so a palavra solta.
public class RegraGatilhos {

    // Procura os gatilhos de venda e guarda as frases encontradas.
    public void aplicarVenda(String original, String textoNormalizado,
                             ResultadoAnalise resultado) {
        coletar(CatalogoGatilhos.GATILHOS_DE_VENDA, original, textoNormalizado,
                resultado.getSinaisDeVenda());
    }

    // Procura os gatilhos de risco e guarda as frases encontradas.
    public void aplicarRisco(String original, String textoNormalizado,
                             ResultadoAnalise resultado) {
        coletar(CatalogoGatilhos.GATILHOS_DE_RISCO, original, textoNormalizado,
                resultado.getSinaisDeRisco());
    }

    // Para cada gatilho da lista, extrai a frase e adiciona no destino.
    private void coletar(List<String> gatilhos, String original,
                         String textoNormalizado, List<String> destino) {
        for (String gatilho : gatilhos) {
            if (textoNormalizado.contains(TextoUtil.normalizar(gatilho))) {
                String frase = TextoUtil.extrairFrase(original, gatilho);
                if (frase != null && !destino.contains(frase)) {
                    destino.add(frase);
                }
            }
        }
    }
}

