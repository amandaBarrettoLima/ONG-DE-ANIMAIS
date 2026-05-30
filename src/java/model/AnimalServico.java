package model;

import java.util.Date;

/**
 * Representa a associacao entre um Animal e um ServicoAdicional.
 * Inclui a forma de pagamento e o valor pago para controle financeiro da ONG.
 */
public class AnimalServico {

    private int              idAnimalServico;
    private Animal           animal;
    private ServicoAdicional servico;
    private Date             dataRealizacao;
    private String           observacao;
    private String           formaPagamento; // pix, debito, credito, dinheiro
    private double           valorPago;      // valor final ja com taxa de credito se aplicavel

    public AnimalServico() {}

    private AnimalServico(Builder b) {
        this.idAnimalServico = b.idAnimalServico;
        this.animal          = b.animal;
        this.servico         = b.servico;
        this.dataRealizacao  = b.dataRealizacao;
        this.observacao      = b.observacao;
        this.formaPagamento  = b.formaPagamento;
        this.valorPago       = b.valorPago;
    }

    public int              getIdAnimalServico() { return idAnimalServico; }
    public Animal           getAnimal()           { return animal; }
    public ServicoAdicional getServico()          { return servico; }
    public Date             getDataRealizacao()   { return dataRealizacao; }
    public String           getObservacao()       { return observacao; }
    public String           getFormaPagamento()   { return formaPagamento; }
    public double           getValorPago()        { return valorPago; }

    public void setIdAnimalServico(int v)          { this.idAnimalServico = v; }
    public void setAnimal(Animal v)                { this.animal          = v; }
    public void setServico(ServicoAdicional v)     { this.servico         = v; }
    public void setDataRealizacao(Date v)          { this.dataRealizacao  = v; }
    public void setObservacao(String v)            { this.observacao      = v; }
    public void setFormaPagamento(String v)        { this.formaPagamento  = v; }
    public void setValorPago(double v)             { this.valorPago       = v; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private int              idAnimalServico;
        private Animal           animal;
        private ServicoAdicional servico;
        private Date             dataRealizacao;
        private String           observacao;
        private String           formaPagamento;
        private double           valorPago;

        public Builder idAnimalServico(int v)         { this.idAnimalServico = v; return this; }
        public Builder animal(Animal v)               { this.animal          = v; return this; }
        public Builder servico(ServicoAdicional v)    { this.servico         = v; return this; }
        public Builder dataRealizacao(Date v)         { this.dataRealizacao  = v; return this; }
        public Builder observacao(String v)           { this.observacao      = v; return this; }
        public Builder formaPagamento(String v)       { this.formaPagamento  = v; return this; }
        public Builder valorPago(double v)            { this.valorPago       = v; return this; }
        public AnimalServico build()                  { return new AnimalServico(this); }
    }
}
