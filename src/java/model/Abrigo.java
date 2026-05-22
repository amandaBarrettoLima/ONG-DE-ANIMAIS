package model;

import java.util.ArrayList;
import java.util.List;

public class Abrigo {

    private int idAbrigo;
    private String nomeAbrigo;
    private String telefone;
    private Endereco endereco;
    private List<Animal> animais;

    public Abrigo() {
        this.animais = new ArrayList<>();
    }

    private Abrigo(Builder builder) {
        this.idAbrigo = builder.idAbrigo;
        this.nomeAbrigo = builder.nomeAbrigo;
        this.telefone = builder.telefone;
        this.endereco = builder.endereco;
        this.animais = builder.animais != null ? builder.animais : new ArrayList<>();
    }

    public int getIdAbrigo() {
        return idAbrigo;
    }

    public void setIdAbrigo(int idAbrigo) {
        this.idAbrigo = idAbrigo;
    }

    public String getNomeAbrigo() {
        return nomeAbrigo;
    }

    public void setNomeAbrigo(String nomeAbrigo) {
        this.nomeAbrigo = nomeAbrigo;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public List<Animal> getAnimais() {
        return animais;
    }

    public void setAnimais(List<Animal> animais) {
        this.animais = animais;
    }

    public void addAnimal(Animal animal) {
        this.animais.add(animal);
    }

    public void removeAnimal(Animal animal) {
        this.animais.remove(animal);
    }

    public List<Animal> listarAnimal() {
        return this.animais;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private int idAbrigo;
        private String nomeAbrigo;
        private String telefone;
        private Endereco endereco;
        private List<Animal> animais;

        public Builder idAbrigo(int v) {
            this.idAbrigo = v;
            return this;
        }

        public Builder nomeAbrigo(String v) {
            this.nomeAbrigo = v;
            return this;
        }

        public Builder telefone(String v) {
            this.telefone = v;
            return this;
        }

        public Builder endereco(Endereco v) {
            this.endereco = v;
            return this;
        }

        public Builder animais(List<Animal> v) {
            this.animais = v;
            return this;
        }

        public Abrigo build() {
            return new Abrigo(this);
        }
    }
}
