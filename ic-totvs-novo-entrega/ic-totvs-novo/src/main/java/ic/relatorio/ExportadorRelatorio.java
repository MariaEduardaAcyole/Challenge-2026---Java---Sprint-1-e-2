package ic.relatorio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

// Exporta relatorios gerados no console para arquivo de texto.
public final class ExportadorRelatorio {

    private ExportadorRelatorio() {
    }

    public static Path salvarConsolidado(String conteudo) throws IOException {
        Path destino = Path.of("relatorio-consolidado.txt");
        Files.write(destino, conteudo.getBytes(StandardCharsets.UTF_8));
        return destino;
    }
}
