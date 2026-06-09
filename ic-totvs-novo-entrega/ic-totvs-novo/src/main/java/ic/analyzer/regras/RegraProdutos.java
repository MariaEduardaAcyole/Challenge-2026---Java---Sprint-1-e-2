package ic.analyzer.regras;

import ic.analyzer.TextoUtil;
import ic.catalogo.CatalogoProdutos;
import ic.model.ResultadoAnalise;

// Regra 1 - Mapeamento de ecossistema.
// Procura produtos TOTVS. Se o produto aparece perto de "nosso" ou
// "atual", e produto em uso; senao, e oportunidade de venda.
public class RegraProdutos {

    private static final String[] INDICADORES_POSSE = {
            "nosso", "nossa", "atual", "ja usamos", "ja temos",
            "usamos o", "temos o"
    };

    public void aplicar(String textoNormalizado, ResultadoAnalise resultado) {
        for (String produto : CatalogoProdutos.PRODUTOS_TOTVS) {
            String produtoNormalizado = TextoUtil.normalizar(produto);
            if (textoNormalizado.contains(produtoNormalizado)) {
                if (ehProdutoAtual(textoNormalizado, produtoNormalizado)) {
                    resultado.getProdutosAtuais().add(produto);
                } else {
                    resultado.getProdutosOportunidade().add(produto);
                }
            }
        }
    }

    // Verifica se ate 25 caracteres antes do produto ha indicador de posse.
    private boolean ehProdutoAtual(String texto, String produto) {
        int posicao = texto.indexOf(produto);
        while (posicao >= 0) {
            int inicio = Math.max(0, posicao - 25);
            String janela = texto.substring(inicio, posicao);
            for (String indicador : INDICADORES_POSSE) {
                if (janela.contains(indicador)) {
                    return true;
                }
            }
            posicao = texto.indexOf(produto, posicao + 1);
        }
        return false;
    }
}

