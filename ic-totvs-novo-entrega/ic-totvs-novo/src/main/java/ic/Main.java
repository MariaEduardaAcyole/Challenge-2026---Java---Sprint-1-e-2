package ic;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

// Ponto de entrada do prototipo.
// Challenge FIAP x TOTVS - Inteligencia Conversacional.
public class Main {

    public static void main(String[] args) {
        // forca a saida em UTF-8, para os acentos aparecerem certos.
        configurarUtf8();
        new MenuConsole().iniciar();
    }

    // Define a saida do console como UTF-8.
    private static void configurarUtf8() {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException erro) {
            // se nao for possivel, segue com a codificacao padrao.
        }
    }
}

