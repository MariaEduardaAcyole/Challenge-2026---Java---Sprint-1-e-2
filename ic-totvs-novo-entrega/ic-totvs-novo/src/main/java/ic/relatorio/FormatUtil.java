package ic.relatorio;

// Funcoes auxiliares de formatacao, usadas pelos relatorios.
public final class FormatUtil {

    private FormatUtil() {
    }

    public static final String LINHA =
            "============================================================";

    // Calcula o percentual de "parte" sobre "total" (evita divisao por 0).
    public static double percentual(int parte, int total) {
        if (total == 0) {
            return 0.0;
        }
        return (parte * 100.0) / total;
    }

    // Completa um texto com espacos a direita ate o tamanho desejado.
    public static String padDireita(String texto, int tamanho) {
        StringBuilder ajustado = new StringBuilder(texto);
        while (ajustado.length() < tamanho) {
            ajustado.append(' ');
        }
        return ajustado.toString();
    }
}

