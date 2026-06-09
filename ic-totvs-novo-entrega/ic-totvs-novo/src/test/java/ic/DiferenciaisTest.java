package ic;

import ic.analyzer.AnalisadorTranscricao;
import ic.model.ResultadoAnalise;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Testes dos diferenciais do slide 16 do PDF:
// elogios, reclamacoes, duvidas de jornada e confianca do cliente.
class DiferenciaisTest {

    // Transcricao montada para cobrir todos os 4 diferenciais.
    private static final String COMPLETA =
            "Voce sempre me atende bem, confio em voce. Gostei muito da "
            + "plataforma nova. O sistema antigo era pessimo. Como "
            + "funciona o trial? Tem desconto?";

    private final AnalisadorTranscricao analisador = new AnalisadorTranscricao();

    @Test
    void deveDetectarElogio() {
        ResultadoAnalise resultado = analisador.analisar(COMPLETA);
        assertFalse(resultado.getElogios().isEmpty());
    }

    @Test
    void deveDetectarReclamacao() {
        ResultadoAnalise resultado = analisador.analisar(COMPLETA);
        assertFalse(resultado.getReclamacoes().isEmpty());
    }

    @Test
    void deveDetectarDuvidaDeJornada() {
        ResultadoAnalise resultado = analisador.analisar(COMPLETA);
        assertFalse(resultado.getDuvidasJornada().isEmpty());
    }

    @Test
    void deveDetectarConfiancaDoCliente() {
        ResultadoAnalise resultado = analisador.analisar(COMPLETA);
        assertTrue(resultado.isClienteConfia());
    }

    @Test
    void textoSemSinaisNaoDeveDetectarNada() {
        ResultadoAnalise resultado = analisador.analisar("Bom dia. Tudo bem?");
        assertTrue(resultado.getElogios().isEmpty());
        assertTrue(resultado.getReclamacoes().isEmpty());
        assertTrue(resultado.getDuvidasJornada().isEmpty());
        assertFalse(resultado.isClienteConfia());
    }
}

