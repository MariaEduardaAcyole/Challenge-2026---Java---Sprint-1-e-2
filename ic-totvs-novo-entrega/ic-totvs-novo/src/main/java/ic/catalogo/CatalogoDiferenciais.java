package ic.catalogo;

import java.util.Arrays;
import java.util.List;

// Palavras-chave dos diferenciais do slide 16 do PDF:
// elogios, reclamacoes, duvidas de jornada e sinais de confianca.
public final class CatalogoDiferenciais {

    private CatalogoDiferenciais() {
    }

    // Elogios diretos a produto ou atendimento.
    public static final List<String> ELOGIOS = Arrays.asList(
            "gostei muito", "muito bom", "excelente", "adoramos",
            "parabens", "ajudou demais", "perfeito", "sensacional",
            "atendeu bem", "valeu a pena", "recomendo"
    );

    // Reclamacoes diretas a produto ou atendimento.
    public static final List<String> RECLAMACOES = Arrays.asList(
            "nao gostei", "muito ruim", "decepcionado", "pessimo",
            "demorado", "travando", "nao resolveu", "deixou a desejar",
            "problema antigo", "ja tive problema", "voltou a falhar"
    );

    // Duvidas tipicas da jornada de compra.
    public static final List<String> DUVIDAS_JORNADA = Arrays.asList(
            "como funciona", "qual o prazo", "quanto custa", "quanto fica",
            "tem trial", "tem teste", "posso testar", "qual a garantia",
            "como migrar", "como integra", "como contrata", "como cobra",
            "tem desconto"
    );

    // Sinais de que o cliente confia no vendedor.
    public static final List<String> CONFIANCA = Arrays.asList(
            "confio em voce", "confio na sua palavra", "como sempre",
            "voce sempre", "voce me ajudou", "como combinado",
            "conforme falamos", "voce e meu contato"
    );
}

