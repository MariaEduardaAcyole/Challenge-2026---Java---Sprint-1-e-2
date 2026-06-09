package ic.model;

// Representa uma reuniao lida do CSV: metadados + transcricao.
public class Reuniao {

    private String idReuniao;
    private String formato;          // AUDIO, VIDEO ou PRESENCIAL
    private String tipoRecurso;      // VENDAS, SUPORTE ou OPERACIONAL
    private String transcricao;      // o texto da conversa
    private String uf;
    private String segmento;         // Varejo, Saude, Tecnologia...
    private String faixaFaturamento;
    private int notaNps;             // 0 a 10

    public String getIdReuniao() {
        return idReuniao;
    }

    public void setIdReuniao(String idReuniao) {
        this.idReuniao = idReuniao;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String getTipoRecurso() {
        return tipoRecurso;
    }

    public void setTipoRecurso(String tipoRecurso) {
        this.tipoRecurso = tipoRecurso;
    }

    public String getTranscricao() {
        return transcricao;
    }

    public void setTranscricao(String transcricao) {
        this.transcricao = transcricao;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getSegmento() {
        return segmento;
    }

    public void setSegmento(String segmento) {
        this.segmento = segmento;
    }

    public String getFaixaFaturamento() {
        return faixaFaturamento;
    }

    public void setFaixaFaturamento(String faixaFaturamento) {
        this.faixaFaturamento = faixaFaturamento;
    }

    public int getNotaNps() {
        return notaNps;
    }

    public void setNotaNps(int notaNps) {
        this.notaNps = notaNps;
    }

    // Classifica o NPS: 0-6 Detrator, 7-8 Neutro, 9-10 Promotor.
    public String getClassificacaoNps() {
        if (notaNps <= 6) {
            return "Detrator";
        } else if (notaNps <= 8) {
            return "Neutro";
        }
        return "Promotor";
    }
}

