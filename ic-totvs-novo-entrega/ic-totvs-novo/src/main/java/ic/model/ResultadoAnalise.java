package ic.model;

import java.util.ArrayList;
import java.util.List;

// Relatorio produzido pelo motor: resultado da analise de uma transcricao.
public class ResultadoAnalise {

    // Itens obrigatorios do PDF (slides 14 e 15).
    private final List<String> produtosAtuais = new ArrayList<>();
    private final List<String> produtosOportunidade = new ArrayList<>();
    private final List<String> concorrentesMencionados = new ArrayList<>();
    private final List<String> sinaisDeVenda = new ArrayList<>();
    private final List<String> sinaisDeRisco = new ArrayList<>();

    // Diferenciais
    private final List<String> elogios = new ArrayList<>();
    private final List<String> reclamacoes = new ArrayList<>();
    private final List<String> duvidasJornada = new ArrayList<>();
    private boolean clienteConfia;

    private Double orcamentoDetectado;         // null se nada detectado
    private String persona = "Nao identificada";
    private Sentimento sentimento = Sentimento.NEUTRO;
    private NivelRisco nivelRisco = NivelRisco.BAIXO;
    private double proporcaoFalaCliente;       // 0.0 a 1.0
    private String coerenciaComNps = "Nao avaliada";

    // ----- getters de listas (sao final, nao precisam de setter) -----
    public List<String> getProdutosAtuais() { return produtosAtuais; }
    public List<String> getProdutosOportunidade() { return produtosOportunidade; }
    public List<String> getConcorrentesMencionados() { return concorrentesMencionados; }
    public List<String> getSinaisDeVenda() { return sinaisDeVenda; }
    public List<String> getSinaisDeRisco() { return sinaisDeRisco; }
    public List<String> getElogios() { return elogios; }
    public List<String> getReclamacoes() { return reclamacoes; }
    public List<String> getDuvidasJornada() { return duvidasJornada; }

    // ----- getters e setters dos demais campos -----
    public boolean isClienteConfia() { return clienteConfia; }
    public void setClienteConfia(boolean valor) { this.clienteConfia = valor; }

    public Double getOrcamentoDetectado() { return orcamentoDetectado; }
    public void setOrcamentoDetectado(Double valor) { this.orcamentoDetectado = valor; }

    public String getPersona() { return persona; }
    public void setPersona(String valor) { this.persona = valor; }

    public Sentimento getSentimento() { return sentimento; }
    public void setSentimento(Sentimento valor) { this.sentimento = valor; }

    public NivelRisco getNivelRisco() { return nivelRisco; }
    public void setNivelRisco(NivelRisco valor) { this.nivelRisco = valor; }

    public double getProporcaoFalaCliente() { return proporcaoFalaCliente; }
    public void setProporcaoFalaCliente(double valor) { this.proporcaoFalaCliente = valor; }

    public String getCoerenciaComNps() { return coerenciaComNps; }
    public void setCoerenciaComNps(String valor) { this.coerenciaComNps = valor; }
}

