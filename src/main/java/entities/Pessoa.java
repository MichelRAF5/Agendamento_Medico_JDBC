package entities;

public abstract class Pessoa {
    protected String nome;
    protected String sobrenomes;

    public Pessoa(String nome, String sobrenomes) {
        this.nome= nome;
        this.sobrenomes= sobrenomes;
    }

    public String getNome() {
        return nome;
    }

    public String getSobrenomes() {
        return sobrenomes;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSobrenomes(String sobrenomes) {
        this.sobrenomes = sobrenomes;
    }
}
