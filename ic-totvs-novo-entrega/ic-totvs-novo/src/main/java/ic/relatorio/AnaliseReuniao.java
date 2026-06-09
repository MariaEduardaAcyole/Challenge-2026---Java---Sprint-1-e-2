package ic.relatorio;

import ic.model.Reuniao;
import ic.model.ResultadoAnalise;

// Pareia uma reuniao com o resultado da sua analise.
// Usada para guardar os dois objetos juntos durante o relatorio.
public class AnaliseReuniao {

    private final Reuniao reuniao;
    private final ResultadoAnalise analise;

    public AnaliseReuniao(Reuniao reuniao, ResultadoAnalise analise) {
        this.reuniao = reuniao;
        this.analise = analise;
    }

    public Reuniao getReuniao() {
        return reuniao;
    }

    public ResultadoAnalise getAnalise() {
        return analise;
    }
}

