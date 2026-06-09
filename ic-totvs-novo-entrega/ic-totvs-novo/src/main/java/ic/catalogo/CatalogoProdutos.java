package ic.catalogo;

import java.util.Arrays;
import java.util.List;

// Catalogo de produtos TOTVS, concorrentes e personas.
// Para reconhecer um item novo, basta edita-lo aqui.
public final class CatalogoProdutos {

    private CatalogoProdutos() {
    }

    // Produtos do ecossistema TOTVS.
    public static final List<String> PRODUTOS_TOTVS = Arrays.asList(
            "Protheus", "RM", "Fluig", "Datasul",
            "TOTVS Techfin", "RD Station", "TOTVS Gestao"
    );

    // Concorrentes conhecidos: mencao a qualquer um e alerta.
    public static final List<String> CONCORRENTES = Arrays.asList(
            "Senior", "SAP", "Oracle", "Sankhya", "Linx", "Microsiga"
    );

    // Personas e seus termos: [nome da persona, termos separados por virgula].
    public static final String[][] PERSONAS = {
            {"Gestor Operacional (decisor tecnico/influenciador)",
                    "gestor,operacional,time de,backoffice,processo"},
            {"Decisor Financeiro (CFO/Controladoria)",
                    "cfo,roi,custo,orcamento,financeiro,controladoria"},
            {"Decisor Executivo (C-Level)",
                    "ceo,diretor,presidente,estrategia,board"},
            {"Usuario Final / Tecnico",
                    "usuario,operador,suporte,chamado,ticket"}
    };
}

