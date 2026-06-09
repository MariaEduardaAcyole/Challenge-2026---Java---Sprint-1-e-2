package ic.model;

// Sentimento geral da conversa. MISTO = satisfeito com uma coisa
// e insatisfeito com outra na mesma reuniao.
public enum Sentimento {

    POSITIVO("Positivo"),
    NEUTRO("Neutro"),
    MISTO("Misto"),
    NEGATIVO("Negativo");

    private final String descricao;

    Sentimento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}

