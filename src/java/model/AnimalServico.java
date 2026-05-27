package model;

import java.util.Date;

/**
 * Representa a associacao entre um Animal e um ServicoAdicional.
 * Cada registro = um servico realizado em um animal especifico.
 */
public class AnimalServico {

    private int            idAnimalServico;
    private Animal         animal;
    private ServicoAdicional servico;
    private Date           dataRealizacao;
    private String         observacao;

    public AnimalServico() {}

    private AnimalServico(Builder b) {
        this.idAnimalServico = b.idAnimalServico;
        this.animal          = b.animal;
        this.servico         = b.servico;
        this.dataRealizacao  = b.dataRealizacao;
        this.observacao      = b.observacao;
    }

    public int             getIdAnimalServico() { return idAnimalServico; }
    public Animal          getAnimal()           { return animal; }
    public ServicoAdicional getServico()         { return servico; }
    public Date            getDataRealizacao()   { return dataRealizacao; }
    public String          getObservacao()       { return observacao; }

    public void setIdAnimalServico(int v)         { this.idAnimalServico = v; }
    public void setAnimal(Animal v)               { this.animal          = v; }
    public void setServico(ServicoAdicional v)    { this.servico         = v; }
    public void setDataRealizacao(Date v)         { this.dataRealizacao  = v; }
    public void setObservacao(String v)           { this.observacao      = v; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private int            idAnimalServico;
        private Animal         animal;
        private ServicoAdicional servico;
        private Date           dataRealizacao;
        private String         observacao;

        public Builder idAnimalServico(int v)          { this.idAnimalServico = v; return this; }
        public Builder animal(Animal v)                { this.animal          = v; return this; }
        public Builder servico(ServicoAdicional v)     { this.servico         = v; return this; }
        public Builder dataRealizacao(Date v)          { this.dataRealizacao  = v; return this; }
        public Builder observacao(String v)            { this.observacao      = v; return this; }
        public AnimalServico build()                   { return new AnimalServico(this); }
    }
}
