package ic.model;

// Nivel de risco de churn (cancelamento) detectado na conversa.
public enum NivelRisco {

    BAIXO("Baixo", "Nenhum sinal relevante de insatisfacao."),
    MEDIO("Medio", "Cliente demonstrou insatisfacao ou duvida."),
    ALTO("Alto", "Cliente avaliando concorrente ou citando cancelamento.");

    private final String rotulo;
    private final String explicacao;

    NivelRisco(String rotulo, String explicacao) {
        this.rotulo = rotulo;
        this.explicacao = explicacao;
    }

    public String getRotulo() {
        return rotulo;
    }

    public String getExplicacao() {
        return explicacao;
    }
}

