package ic.analyzer.regras;

import ic.analyzer.TextoUtil;
import ic.catalogo.CatalogoDiferenciais;
import ic.model.ResultadoAnalise;

import java.util.List;

// Diferencial do slide 16 do PDF: separa elogios de reclamacoes.
// Diferente do sentimento (que da uma nota geral), aqui guarda a
// frase de contexto para cada elogio e reclamacao especifica.
public class RegraFeedback {

    public void aplicar(String original, String textoNormalizado,
                        ResultadoAnalise resultado) {
        coletarFrases(CatalogoDiferenciais.ELOGIOS,
                original, textoNormalizado, resultado.getElogios());
        coletarFrases(CatalogoDiferenciais.RECLAMACOES,
                original, textoNormalizado, resultado.getReclamacoes());
    }

    // Para cada termo da lista, extrai a frase inteira e adiciona no destino.
    private void coletarFrases(List<String> termos, String original,
                               String textoNormalizado, List<String> destino) {
        for (String termo : termos) {
            if (textoNormalizado.contains(TextoUtil.normalizar(termo))) {
                String frase = TextoUtil.extrairFrase(original, termo);
                if (frase != null && !destino.contains(frase)) {
                    destino.add(frase);
                }
            }
        }
    }
}

