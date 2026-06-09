package ic;

import ic.csv.LeitorReunioes;
import ic.model.Reuniao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Testes do leitor de CSV.
// Usam um arquivo temporario para nao depender do CSV real.
class LeitorReunioesTest {

    private static final String CABECALHO =
            "ID_MEETING,DT_MEETING,FORMATO_MEETING,ID_STATUS_MEETING,"
            + "STATUS_MEETING,DURACAO_MEETING,CODT,TP_RECURSO,FLG_EXTERNO,"
            + "DT_CRIACAO,ANON_TRANSCRICAO,UF,CNAE,NOME_UNIDADE,"
            + "NOME_SEGMENTO,FAIXA_FATURAMENTO_CLIENTE,DT_ULTIMA_PESQUISA,"
            + "NOTA_NPS";

    // Transcricao com quebra de linha dentro das aspas, como no CSV real.
    private static final String LINHA_1 =
            "1000000,2025-03-23,VIDEO,3,COMPLETED,01:00:00,T1,"
            + "VENDAS,True,2025-03-19,"
            + "\"[LOCUTOR 1]: Bom dia.\n[LOCUTOR 2]: Bom dia, tudo bem?\","
            + "SP,6209,Tech Solutions,Varejo,100K-500K,2025-04-02,8";

    @Test
    void deveLerNumeroCorretoDeReunioes(@TempDir Path pasta) throws IOException {
        Path arquivo = criarCsv(pasta, CABECALHO + "\r\n" + LINHA_1);
        List<Reuniao> reunioes = new LeitorReunioes().ler(arquivo.toString());
        assertEquals(1, reunioes.size());
    }

    @Test
    void deveLerOsCamposCorretamente(@TempDir Path pasta) throws IOException {
        Path arquivo = criarCsv(pasta, CABECALHO + "\r\n" + LINHA_1);
        Reuniao reuniao = new LeitorReunioes().ler(arquivo.toString()).get(0);

        assertEquals("1000000", reuniao.getIdReuniao());
        assertEquals("VIDEO", reuniao.getFormato());
        assertEquals("VENDAS", reuniao.getTipoRecurso());
        assertEquals("Varejo", reuniao.getSegmento());
        assertEquals(8, reuniao.getNotaNps());
    }

    @Test
    void deveLerTranscricaoComQuebraDeLinhaInterna(@TempDir Path pasta)
            throws IOException {
        Path arquivo = criarCsv(pasta, CABECALHO + "\r\n" + LINHA_1);
        Reuniao reuniao = new LeitorReunioes().ler(arquivo.toString()).get(0);
        assertTrue(reuniao.getTranscricao().contains("[LOCUTOR 1]"));
        assertTrue(reuniao.getTranscricao().contains("[LOCUTOR 2]"));
    }

    @Test
    void classificacaoNpsDeveSeguirPadraoDeMercado() {
        Reuniao reuniao = new Reuniao();
        reuniao.setNotaNps(3);
        assertEquals("Detrator", reuniao.getClassificacaoNps());
        reuniao.setNotaNps(7);
        assertEquals("Neutro", reuniao.getClassificacaoNps());
        reuniao.setNotaNps(10);
        assertEquals("Promotor", reuniao.getClassificacaoNps());
    }

    private Path criarCsv(Path pasta, String conteudo) throws IOException {
        Path arquivo = pasta.resolve("teste.csv");
        Files.write(arquivo, conteudo.getBytes(StandardCharsets.UTF_8));
        return arquivo;
    }
}

