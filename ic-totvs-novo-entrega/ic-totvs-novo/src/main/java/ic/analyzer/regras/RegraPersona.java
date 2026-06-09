package ic.analyzer.regras;

import ic.analyzer.TextoUtil;
import ic.catalogo.CatalogoProdutos;
import ic.model.ResultadoAnalise;

// Regra 6 - Identificacao de persona.
// Conta quantos termos de cada persona aparecem no texto e escolhe
// a persona com mais acertos.
public class RegraPersona {

    public void aplicar(String textoNormalizado, ResultadoAnalise resultado) {
        String melhorPersona = "Nao identificada";
        int melhorPontuacao = 0;

        for (String[] persona : CatalogoProdutos.PERSONAS) {
            int pontuacao = contarTermos(textoNormalizado, persona[1]);
            if (pontuacao > melhorPontuacao) {
                melhorPontuacao = pontuacao;
                melhorPersona = persona[0];
            }
        }
        resultado.setPersona(melhorPersona);
    }

    // Conta quantos termos (separados por virgula) aparecem no texto.
    private int contarTermos(String textoNormalizado, String termos) {
        int pontuacao = 0;
        for (String termo : termos.split(",")) {
            if (textoNormalizado.contains(TextoUtil.normalizar(termo.trim()))) {
                pontuacao++;
            }
        }
        return pontuacao;
    }
}

