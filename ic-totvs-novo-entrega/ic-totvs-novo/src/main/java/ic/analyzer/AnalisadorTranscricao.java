package ic.analyzer;

import ic.analyzer.regras.RegraConcorrentes;
import ic.analyzer.regras.RegraConfianca;
import ic.analyzer.regras.RegraDuvidas;
import ic.analyzer.regras.RegraFeedback;
import ic.analyzer.regras.RegraGatilhos;
import ic.analyzer.regras.RegraOrcamento;
import ic.analyzer.regras.RegraPersona;
import ic.analyzer.regras.RegraProdutos;
import ic.analyzer.regras.RegraProporcaoFala;
import ic.analyzer.regras.RegraRisco;
import ic.analyzer.regras.RegraSentimento;
import ic.model.ResultadoAnalise;

// Motor de analise da transcricao.
// Orquestrador: cada regra esta em sua propria classe (pacote regras),
// e aqui elas sao aplicadas na ordem certa.
public class AnalisadorTranscricao {

    private final RegraProdutos regraProdutos = new RegraProdutos();
    private final RegraConcorrentes regraConcorrentes = new RegraConcorrentes();
    private final RegraGatilhos regraGatilhos = new RegraGatilhos();
    private final RegraOrcamento regraOrcamento = new RegraOrcamento();
    private final RegraPersona regraPersona = new RegraPersona();
    private final RegraSentimento regraSentimento = new RegraSentimento();
    private final RegraProporcaoFala regraFala = new RegraProporcaoFala();
    private final RegraRisco regraRisco = new RegraRisco();
    // Diferenciais do slide 16 do PDF:
    private final RegraFeedback regraFeedback = new RegraFeedback();
    private final RegraDuvidas regraDuvidas = new RegraDuvidas();
    private final RegraConfianca regraConfianca = new RegraConfianca();

    // Analisa a transcricao e devolve o relatorio.
    public ResultadoAnalise analisar(String transcricao) {
        ResultadoAnalise resultado = new ResultadoAnalise();
        if (transcricao == null || transcricao.isBlank()) {
            return resultado;
        }
        String textoNormalizado = TextoUtil.normalizar(transcricao);

        regraProdutos.aplicar(textoNormalizado, resultado);
        regraConcorrentes.aplicar(textoNormalizado, resultado);
        regraGatilhos.aplicarVenda(transcricao, textoNormalizado, resultado);
        regraGatilhos.aplicarRisco(transcricao, textoNormalizado, resultado);
        regraOrcamento.aplicar(transcricao, resultado);
        regraPersona.aplicar(textoNormalizado, resultado);
        regraSentimento.aplicar(textoNormalizado, resultado);
        regraFala.aplicar(transcricao, resultado);
        regraFeedback.aplicar(transcricao, textoNormalizado, resultado);
        regraDuvidas.aplicar(transcricao, textoNormalizado, resultado);
        regraConfianca.aplicar(textoNormalizado, resultado);
        regraRisco.definirPeloTexto(resultado);

        return resultado;
    }

    // Cruza a analise com o NPS. Chamar ANTES de ajustarRiscoComNps.
    public void avaliarCoerenciaComNps(ResultadoAnalise resultado, int notaNps) {
        regraRisco.avaliarCoerencia(resultado, notaNps);
    }

    // Ajusta o risco final considerando o NPS do cliente.
    public void ajustarRiscoComNps(ResultadoAnalise resultado, int notaNps) {
        regraRisco.ajustarComNps(resultado, notaNps);
    }
}

