package model;

public class ServicoAdicional {

    private int    idServico;
    private String nomeServico;
    private String descricao;
    private double valor;

    public ServicoAdicional() {}

    private ServicoAdicional(Builder b) {
        this.idServico   = b.idServico;
        this.nomeServico = b.nomeServico;
        this.descricao   = b.descricao;
        this.valor       = b.valor;
    }

    public int    getIdServico()   { return idServico; }
    public String getNomeServico() { return nomeServico; }
    public String getDescricao()   { return descricao; }
    public double getValor()       { return valor; }

    public void setIdServico(int idServico)       { this.idServico   = idServico; }
    public void setNomeServico(String nomeServico){ this.nomeServico = nomeServico; }
    public void setDescricao(String descricao)    { this.descricao   = descricao; }
    public void setValor(double valor)            { this.valor       = valor; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private int    idServico;
        private String nomeServico;
        private String descricao;
        private double valor;

        public Builder idServico(int v)       { this.idServico   = v; return this; }
        public Builder nomeServico(String v)  { this.nomeServico = v; return this; }
        public Builder descricao(String v)    { this.descricao   = v; return this; }
        public Builder valor(double v)        { this.valor       = v; return this; }
        public ServicoAdicional build()       { return new ServicoAdicional(this); }
    }
}
