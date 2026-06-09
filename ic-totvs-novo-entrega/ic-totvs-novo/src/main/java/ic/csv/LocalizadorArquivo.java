package ic.csv;

import java.io.File;
import java.io.FileNotFoundException;

// Procura o arquivo CSV em pastas conhecidas, para evitar o erro
// "arquivo nao encontrado" quando o programa roda de outro diretorio.
public final class LocalizadorArquivo {

    private LocalizadorArquivo() {
    }

    // Pastas onde o arquivo e procurado, em ordem.
    private static final String[] PASTAS = {
            "", "src/main/resources/", "resources/", "../",
            "ic-totvs/src/main/resources/", "target/classes/"
    };

    // Devolve o arquivo se encontrado; senao lanca FileNotFoundException.
    public static File localizar(String caminhoInformado)
            throws FileNotFoundException {
        // 1) o caminho informado existe? usa ele direto.
        File arquivo = new File(caminhoInformado);
        if (arquivo.isFile()) {
            return arquivo;
        }

        // 2) procura so o nome do arquivo nas pastas conhecidas.
        String nome = new File(caminhoInformado).getName();
        for (String pasta : PASTAS) {
            File tentativa = new File(pasta + nome);
            if (tentativa.isFile()) {
                System.out.println("Arquivo encontrado em: "
                        + tentativa.getPath());
                return tentativa;
            }
        }

        // 3) nao achou: avisa onde procurou.
        throw new FileNotFoundException("Arquivo '" + nome
                + "' nao encontrado.\n    Pasta atual: "
                + new File("").getAbsolutePath()
                + "\n    Use a opcao 3 e informe o caminho completo.");
    }
}

