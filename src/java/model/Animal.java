package model;

import java.util.Date;

public class Animal {

    private int idAnimal;
    private String nomeAnimal;
    private String especie;
    private String raca;
    private int idade;
    private String sexo;
    private double peso;
    private boolean vacinado;
    private Date dataEntrada;
    private String cor;
    private Abrigo abrigo;

    public Animal() {
    }

    private Animal(Builder builder) {
        this.idAnimal = builder.idAnimal;
        this.nomeAnimal = builder.nomeAnimal;
        this.especie = builder.especie;
        this.raca = builder.raca;
        this.idade = builder.idade;
        this.sexo = builder.sexo;
        this.peso = builder.peso;
        this.vacinado = builder.vacinado;
        this.dataEntrada = builder.dataEntrada;
        this.cor = builder.cor;
        this.abrigo = builder.abrigo;
    }

    public int getIdAnimal() {
        return idAnimal;
    }

    public void setIdAnimal(int idAnimal) {
        this.idAnimal = idAnimal;
    }

    public String getNomeAnimal() {
        return nomeAnimal;
    }

    public void setNomeAnimal(String nomeAnimal) {
        this.nomeAnimal = nomeAnimal;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public boolean getVacinado() {
        return vacinado;
    }

    public void setVacinado(boolean vacinado) {
        this.vacinado = vacinado;
    }

    public Date getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(Date dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Abrigo getAbrigo() {
        return abrigo;
    }

    public void setAbrigo(Abrigo abrigo) {
        this.abrigo = abrigo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private int idAnimal;
        private String nomeAnimal;
        private String especie;
        private String raca;
        private int idade;
        private String sexo;
        private double peso;
        private boolean vacinado;
        private Date dataEntrada;
        private String cor;
        private Abrigo abrigo;

        public Builder idAnimal(int v) {
            this.idAnimal = v;
            return this;
        }

        public Builder nomeAnimal(String v) {
            this.nomeAnimal = v;
            return this;
        }

        public Builder especie(String v) {
            this.especie = v;
            return this;
        }

        public Builder raca(String v) {
            this.raca = v;
            return this;
        }

        public Builder idade(int v) {
            this.idade = v;
            return this;
        }

        public Builder sexo(String v) {
            this.sexo = v;
            return this;
        }

        public Builder peso(double v) {
            this.peso = v;
            return this;
        }

        public Builder vacinado(boolean v) {
            this.vacinado = v;
            return this;
        }

        public Builder dataEntrada(Date v) {
            this.dataEntrada = v;
            return this;
        }

        public Builder cor(String v) {
            this.cor = v;
            return this;
        }

        public Builder abrigo(Abrigo v) {
            this.abrigo = v;
            return this;
        }

        public Animal build() {
            return new Animal(this);
        }
    }
}
