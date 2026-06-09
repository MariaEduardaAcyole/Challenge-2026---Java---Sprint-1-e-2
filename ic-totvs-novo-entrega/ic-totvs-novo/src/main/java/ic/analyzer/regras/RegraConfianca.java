package ic.analyzer.regras;

import ic.analyzer.TextoUtil;
import ic.catalogo.CatalogoDiferenciais;
import ic.model.ResultadoAnalise;

// Diferencial do slide 16 do PDF: "considera o vendedor uma pessoa
// de confianca?". Marca como true se aparecer pelo menos uma
// expressao do catalogo de confianca na conversa.
public class RegraConfianca {

    public void aplicar(String textoNormalizado, ResultadoAnalise resultado) {
        for (String termo : CatalogoDiferenciais.CONFIANCA) {
            if (textoNormalizado.contains(TextoUtil.normalizar(termo))) {
                resultado.setClienteConfia(true);
                return;     // basta um sinal positivo
            }
        }
    }
}

