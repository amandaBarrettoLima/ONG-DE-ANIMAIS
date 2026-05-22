package model;

public class Endereco {

    private int idEndereco;
    private String rua;
    private int numero;
    private String cidade;
    private String cep;

    public Endereco() {
    }

    private Endereco(Builder builder) {
        this.idEndereco = builder.idEndereco;
        this.rua = builder.rua;
        this.numero = builder.numero;
        this.cidade = builder.cidade;
        this.cep = builder.cep;
    }

    public int getIdEndereco() {
        return idEndereco;
    }

    public void setIdEndereco(int idEndereco) {
        this.idEndereco = idEndereco;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private int idEndereco;
        private String rua;
        private int numero;
        private String cidade;
        private String cep;

        public Builder idEndereco(int v) {
            this.idEndereco = v;
            return this;
        }

        public Builder rua(String v) {
            this.rua = v;
            return this;
        }

        public Builder numero(int v) {
            this.numero = v;
            return this;
        }

        public Builder cidade(String v) {
            this.cidade = v;
            return this;
        }

        public Builder cep(String v) {
            this.cep = v;
            return this;
        }

        public Endereco build() {
            return new Endereco(this);
        }
    }
}
