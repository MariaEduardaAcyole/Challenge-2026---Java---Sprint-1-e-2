package ic.catalogo;

import java.util.Arrays;
import java.util.List;

// Catalogo de gatilhos (venda e risco) e palavras de sentimento.
public final class CatalogoGatilhos {

    private CatalogoGatilhos() {
    }

    // Gatilhos de compra: quando aparecem, ha chance de oportunidade.
    public static final List<String> GATILHOS_DE_VENDA = Arrays.asList(
            "preciso", "quero", "gostaria de", "esta sofrendo",
            "sofrendo muito", "manual", "consolidar", "contratar",
            "expandir", "modulo", "proposta", "orcamento", "integra",
            "resultado", "fechar negocio", "querendo conversar",
            "novas solucoes"
    );

    // Gatilhos de risco: indicam insatisfacao ou possivel cancelamento.
    public static final List<String> GATILHOS_DE_RISCO = Arrays.asList(
            "cancelar", "cancelamento", "insatisfeito", "problema",
            "reclamacao", "lento", "nao funciona", "decepcionado",
            "avaliando", "viu uma demo", "vimos uma demo", "demo da",
            "pensando em trocar", "caro demais"
    );

    // Palavras positivas, usadas no calculo de sentimento.
    public static final List<String> PALAVRAS_POSITIVAS = Arrays.asList(
            "gostei", "gostou", "otimo", "excelente", "satisfeito",
            "bom", "atende", "ajudou", "perfeito", "tranquilo"
    );

    // Palavras negativas, usadas no calculo de sentimento.
    public static final List<String> PALAVRAS_NEGATIVAS = Arrays.asList(
            "ruim", "sofrendo", "frustrado", "problema", "lento",
            "dificil", "complicado", "manual", "reclamacao", "decepcionado"
    );
}

