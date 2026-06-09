package ic;

import ic.analyzer.AnalisadorTranscricao;
import ic.model.NivelRisco;
import ic.model.ResultadoAnalise;
import ic.model.Sentimento;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Testes do motor de analise.
// Validam, com a transcricao de exemplo do PDF, se cada regra
// produz o resultado esperado pela TOTVS (slide 15).
class AnalisadorTranscricaoTest {

    private static final String EXEMPLO = DadosExemplo.TRANSCRICAO;
    private final AnalisadorTranscricao analisador = new AnalisadorTranscricao();

    @Test
    void deveIdentificarProtheusComoProdutoAtual() {
        ResultadoAnalise resultado = analisador.analisar(EXEMPLO);
        assertTrue(resultado.getProdutosAtuais().contains("Protheus"));
    }

    @Test
    void deveIdentificarRmComoOportunidade() {
        ResultadoAnalise resultado = analisador.analisar(EXEMPLO);
        assertTrue(resultado.getProdutosOportunidade().contains("RM"));
    }

    @Test
    void deveDetectarConcorrenteSenior() {
        ResultadoAnalise resultado = analisador.analisar(EXEMPLO);
        assertTrue(resultado.getConcorrentesMencionados().contains("Senior"));
    }

    @Test
    void deveClassificarRiscoComoAlto() {
        ResultadoAnalise resultado = analisador.analisar(EXEMPLO);
        assertEquals(NivelRisco.ALTO, resultado.getNivelRisco());
    }

    @Test
    void deveExplicarRiscoPorDemoDeConcorrente() {
        ResultadoAnalise resultado = analisador.analisar(EXEMPLO);
        assertFalse(resultado.getSinaisDeRisco().isEmpty());
    }

    @Test
    void deveDetectarOrcamentoDeCinquentaMil() {
        ResultadoAnalise resultado = analisador.analisar(EXEMPLO);
        assertNotNull(resultado.getOrcamentoDetectado());
        assertEquals(50000.0, resultado.getOrcamentoDetectado(), 0.01);
    }

    @Test
    void deveClassificarSentimentoComoMisto() {
        ResultadoAnalise resultado = analisador.analisar(EXEMPLO);
        assertEquals(Sentimento.MISTO, resultado.getSentimento());
    }

    @Test
    void textoVazioDeveRetornarRelatorioEmBranco() {
        ResultadoAnalise resultado = analisador.analisar("");
        assertTrue(resultado.getProdutosAtuais().isEmpty());
        assertEquals(NivelRisco.BAIXO, resultado.getNivelRisco());
    }

    @Test
    void textoNuloNaoDeveLancarExcecao() {
        assertDoesNotThrow(() -> analisador.analisar(null));
    }

    @Test
    void npsBaixoDeveElevarRiscoParaAlto() {
        ResultadoAnalise resultado = analisador.analisar(
                "[LOCUTOR 1]: Bom dia. [LOCUTOR 2]: Bom dia.");
        analisador.ajustarRiscoComNps(resultado, 2);
        assertEquals(NivelRisco.ALTO, resultado.getNivelRisco());
    }

    @Test
    void npsAltoNaoDeveDiminuirRiscoDoTexto() {
        ResultadoAnalise resultado = analisador.analisar(EXEMPLO);
        analisador.ajustarRiscoComNps(resultado, 10);
        assertEquals(NivelRisco.ALTO, resultado.getNivelRisco());
    }
}

