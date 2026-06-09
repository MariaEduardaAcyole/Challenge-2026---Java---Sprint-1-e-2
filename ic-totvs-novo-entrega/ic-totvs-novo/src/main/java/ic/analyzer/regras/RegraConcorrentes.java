package ic.analyzer.regras;

import ic.analyzer.TextoUtil;
import ic.catalogo.CatalogoProdutos;
import ic.model.ResultadoAnalise;

// Regra 2 - Deteccao de concorrentes citados na conversa.
public class RegraConcorrentes {

    public void aplicar(String textoNormalizado, ResultadoAnalise resultado) {
        for (String concorrente : CatalogoProdutos.CONCORRENTES) {
            if (textoNormalizado.contains(TextoUtil.normalizar(concorrente))) {
                resultado.getConcorrentesMencionados().add(concorrente);
            }
        }
    }
}

