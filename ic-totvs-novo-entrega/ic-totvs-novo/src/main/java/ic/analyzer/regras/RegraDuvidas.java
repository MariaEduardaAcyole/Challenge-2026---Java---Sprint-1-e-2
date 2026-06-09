package ic.analyzer.regras;

import ic.analyzer.TextoUtil;
import ic.catalogo.CatalogoDiferenciais;
import ic.model.ResultadoAnalise;

// Indica em que etapa o cliente esta: precificacao, contrato, prazo,
// trial, migracao etc. Ajuda o vendedor a preparar a proxima reuniao.
public class RegraDuvidas {

    public void aplicar(String original, String textoNormalizado,
                        ResultadoAnalise resultado) {
        for (String termo : CatalogoDiferenciais.DUVIDAS_JORNADA) {
            if (textoNormalizado.contains(TextoUtil.normalizar(termo))) {
                String frase = TextoUtil.extrairFrase(original, termo);
                if (frase != null && !resultado.getDuvidasJornada().contains(frase)) {
                    resultado.getDuvidasJornada().add(frase);
                }
            }
        }
    }
}

