package ic;

import ic.analyzer.AnalisadorTranscricao;
import ic.csv.LeitorReunioes;
import ic.model.Reuniao;
import ic.model.ResultadoAnalise;
import ic.relatorio.ExportadorRelatorio;
import ic.relatorio.RelatorioFormatter;
import ic.relatorio.RelatorioLote;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

// Menu interativo de console: le a opcao do usuario e executa a acao.
public class MenuConsole {

    private static final String CSV_PADRAO = "reunioes_transcricoes_mockado.csv";

    private final Scanner scanner = new Scanner(System.in);
    private final AnalisadorTranscricao analisador = new AnalisadorTranscricao();

    // Inicia o loop do menu, ate o usuario escolher sair.
    public void iniciar() {
        MenuView.cabecalho();
        boolean executando = true;
        while (executando) {
            MenuView.opcoes();
            executando = tratarOpcao(scanner.nextLine().trim());
        }
        scanner.close();
    }

    // Executa a acao escolhida. Devolve false se for para sair.
    private boolean tratarOpcao(String opcao) {
        switch (opcao) {
            case "1":
                processarCsv(CSV_PADRAO);
                return true;
            case "2":
                analisarTexto(DadosExemplo.TRANSCRICAO);
                return true;
            case "3":
                System.out.print("\nCaminho do CSV: ");
                processarCsv(scanner.nextLine().trim());
                return true;
            case "4":
                System.out.println("\nCole a transcricao e tecle ENTER:");
                analisarTexto(scanner.nextLine());
                return true;
            case "0":
                System.out.println("\nEncerrando. #SOMOSTOTVS");
                return false;
            default:
                System.out.println("\n[!] Opcao invalida.");
                return true;
        }
    }

    // Le o CSV e exibe o relatorio consolidado.
    private void processarCsv(String caminho) {
        try {
            System.out.println("\nLendo: " + caminho + " ...");
            List<Reuniao> reunioes = new LeitorReunioes().ler(caminho);
            if (reunioes.isEmpty()) {
                System.out.println("[!] Nenhuma reuniao encontrada.");
                return;
            }
            System.out.println(reunioes.size() + " reunioes carregadas.\n");
            String relatorio = new RelatorioLote().processar(reunioes);
            System.out.println(relatorio);
            Path arquivo = ExportadorRelatorio.salvarConsolidado(relatorio);
            System.out.println("Relatorio exportado em: " + arquivo);
        } catch (IOException erro) {
            System.out.println("[!] Erro: " + erro.getMessage());
        }
    }

    // Analisa uma transcricao avulsa e exibe o relatorio.
    private void analisarTexto(String transcricao) {
        if (transcricao == null || transcricao.isBlank()) {
            System.out.println("\n[!] Transcricao vazia.");
            return;
        }
        ResultadoAnalise resultado = analisador.analisar(transcricao);
        System.out.println("\n" + RelatorioFormatter.formatar(resultado));
    }
}

