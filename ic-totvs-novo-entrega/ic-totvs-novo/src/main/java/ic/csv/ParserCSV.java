package ic.csv;

import java.util.ArrayList;
import java.util.List;

// Parser generico de CSV.
// Detalhe importante: a transcricao tem quebras de linha DENTRO das
// aspas. Por isso o parser le caractere por caractere e so encerra
// um registro/campo quando esta FORA de um par de aspas.
public final class ParserCSV {

    private ParserCSV() {
    }

    // Quebra o texto em registros (linhas logicas).
    public static List<String> separarRegistros(String conteudo) {
        List<String> registros = new ArrayList<>();
        StringBuilder atual = new StringBuilder();
        boolean dentroDeAspas = false;

        for (int indice = 0; indice < conteudo.length(); indice++) {
            char caractere = conteudo.charAt(indice);
            if (caractere == '"') {
                dentroDeAspas = !dentroDeAspas;
                atual.append(caractere);
            } else if ((caractere == '\n' || caractere == '\r')
                    && !dentroDeAspas) {
                adicionarSeNaoVazio(registros, atual);
            } else {
                atual.append(caractere);
            }
        }
        adicionarSeNaoVazio(registros, atual);
        return registros;
    }

    // Quebra um registro em campos, usando a virgula como separador.
    public static List<String> separarCampos(String registro) {
        List<String> campos = new ArrayList<>();
        StringBuilder atual = new StringBuilder();
        boolean dentroDeAspas = false;

        for (int indice = 0; indice < registro.length(); indice++) {
            char caractere = registro.charAt(indice);
            if (caractere == '"') {
                dentroDeAspas = !dentroDeAspas;
            } else if (caractere == ',' && !dentroDeAspas) {
                campos.add(atual.toString());
                atual.setLength(0);
            } else {
                atual.append(caractere);
            }
        }
        campos.add(atual.toString());
        return campos;
    }

    // Adiciona o conteudo do buffer na lista, se nao estiver vazio.
    private static void adicionarSeNaoVazio(List<String> lista,
                                            StringBuilder buffer) {
        if (buffer.length() > 0) {
            lista.add(buffer.toString());
            buffer.setLength(0);
        }
    }
}

