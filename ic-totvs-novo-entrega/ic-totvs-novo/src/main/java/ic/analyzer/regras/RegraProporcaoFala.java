package ic.analyzer.regras;

import ic.model.ResultadoAnalise;

// Regra 8 - Proporcao de fala cliente x vendedor.
// Aceita os marcadores [LOCUTOR 1/2] (CSV, locutor 2 = cliente) e
// "Cliente:" / "Vendedor:". Vendas boas tem o cliente falando mais.
public class RegraProporcaoFala {

    public void aplicar(String original, ResultadoAnalise resultado) {
        String texto = original.toLowerCase();
        int cliente;
        int vendedor;

        if (texto.contains("[locutor")) {
            cliente = contarFala(texto, "[locutor 2]:");
            vendedor = contarFala(texto, "[locutor 1]:");
        } else {
            cliente = contarFala(texto, "cliente:");
            vendedor = contarFala(texto, "vendedor:");
        }

        int total = cliente + vendedor;
        if (total > 0) {
            resultado.setProporcaoFalaCliente((double) cliente / total);
        }
    }

    // Conta as palavras ditas por um locutor, da ocorrencia do marcador
    // ate o proximo marcador (de qualquer locutor).
    private int contarFala(String texto, String marcador) {
        int total = 0;
        int posicao = texto.indexOf(marcador);
        while (posicao >= 0) {
            int inicio = posicao + marcador.length();
            int fim = proximoMarcador(texto, inicio);
            String fala = texto.substring(inicio, fim).trim();
            if (!fala.isEmpty()) {
                total += fala.split("\\s+").length;
            }
            posicao = texto.indexOf(marcador, fim);
        }
        return total;
    }

    // Acha a posicao do proximo marcador de locutor.
    private int proximoMarcador(String texto, int aPartirDe) {
        int[] posicoes = {
                texto.indexOf("[locutor 1]:", aPartirDe),
                texto.indexOf("[locutor 2]:", aPartirDe),
                texto.indexOf("cliente:", aPartirDe),
                texto.indexOf("vendedor:", aPartirDe)
        };
        int menor = texto.length();
        for (int posicao : posicoes) {
            if (posicao >= 0) {
                menor = Math.min(menor, posicao);
            }
        }
        return menor;
    }
}

