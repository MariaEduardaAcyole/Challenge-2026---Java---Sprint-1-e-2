package ic.csv;

import ic.model.Reuniao;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

// Le o CSV de reunioes e devolve uma lista de objetos Reuniao.
public class LeitorReunioes {

    // Le o arquivo: localiza, faz o parsing e monta os objetos.
    public List<Reuniao> ler(String caminhoArquivo) throws IOException {
        File arquivo = LocalizadorArquivo.localizar(caminhoArquivo);
        String conteudo = lerArquivoInteiro(arquivo);
        List<String> registros = ParserCSV.separarRegistros(conteudo);

        List<Reuniao> reunioes = new ArrayList<>();
        // o registro 0 e o cabecalho: comeca do indice 1.
        for (int indice = 1; indice < registros.size(); indice++) {
            String registro = registros.get(indice).trim();
            if (registro.isEmpty()) {
                continue;
            }
            Reuniao reuniao = montar(ParserCSV.separarCampos(registro));
            if (reuniao != null) {
                reunioes.add(reuniao);
            }
        }
        return reunioes;
    }

    // Le todo o conteudo do arquivo em uma String (UTF-8).
    private String lerArquivoInteiro(File arquivo) throws IOException {
        StringBuilder texto = new StringBuilder();
        try (BufferedReader leitor = new BufferedReader(new InputStreamReader(
                new FileInputStream(arquivo), StandardCharsets.UTF_8))) {
            int caractere;
            while ((caractere = leitor.read()) != -1) {
                texto.append((char) caractere);
            }
        }
        return texto.toString();
    }

    // Monta um objeto Reuniao a partir dos campos (ordem do cabecalho).
    private Reuniao montar(List<String> campos) {
        if (campos.size() < 18) {   // linha incompleta: ignora.
            return null;
        }
        Reuniao reuniao = new Reuniao();
        reuniao.setIdReuniao(campos.get(0).trim());
        reuniao.setFormato(campos.get(2).trim());
        reuniao.setTipoRecurso(campos.get(7).trim());
        reuniao.setTranscricao(campos.get(10).trim());
        reuniao.setUf(campos.get(11).trim());
        reuniao.setSegmento(campos.get(14).trim());
        reuniao.setFaixaFaturamento(campos.get(15).trim());
        reuniao.setNotaNps(paraInt(campos.get(17).trim()));
        return reuniao;
    }

    // Converte texto para int; se der erro, devolve 0.
    private int paraInt(String valor) {
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException erro) {
            return 0;
        }
    }
}

