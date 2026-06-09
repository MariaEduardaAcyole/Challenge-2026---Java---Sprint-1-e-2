package ic.analyzer;

import java.text.Normalizer;
import java.util.List;

// Funcoes auxiliares de texto, compartilhadas pelas regras de analise.
public final class TextoUtil {

    private TextoUtil() {
    }

    // Normaliza o texto: minusculas e sem acentos.
    // Ex: "Esta Sofrendo" -> "esta sofrendo".
    public static String normalizar(String texto) {
        if (texto == null) {
            return "";
        }
        String semAcento = Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        return semAcento.toLowerCase();
    }

    // Conta quantas palavras de uma lista aparecem no texto normalizado.
    public static int contarOcorrencias(String textoNormalizado,
                                        List<String> palavras) {
        int total = 0;
        for (String palavra : palavras) {
            if (textoNormalizado.contains(normalizar(palavra))) {
                total++;
            }
        }
        return total;
    }

    // Dado um termo, devolve a frase inteira (entre pontos) onde ele aparece.
    public static String extrairFrase(String original, String termo) {
        String textoNormalizado = normalizar(original);
        int posicao = textoNormalizado.indexOf(normalizar(termo));
        if (posicao < 0) {
            return null;
        }
        int inicio = limiteFrase(original, posicao, false);
        int fim = limiteFrase(original, posicao, true);
        return original.substring(inicio, fim).trim();
    }

    // Acha o inicio (avancando=false) ou o fim (avancando=true) da frase.
    private static int limiteFrase(String texto, int posicao,
                                   boolean avancando) {
        if (avancando) {
            for (int indice = posicao; indice < texto.length(); indice++) {
                if (ehPontoFinal(texto.charAt(indice))) {
                    return indice + 1;
                }
            }
            return texto.length();
        }
        for (int indice = posicao; indice > 0; indice--) {
            if (ehPontoFinal(texto.charAt(indice - 1))) {
                return indice;
            }
        }
        return 0;
    }

    // Diz se o caractere encerra uma frase.
    private static boolean ehPontoFinal(char caractere) {
        return caractere == '.' || caractere == '!' || caractere == '?';
    }
}

