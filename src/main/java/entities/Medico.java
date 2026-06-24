package entities;

public final class Medico extends Pessoa{
    private Integer id;
    private String especialidade;

    public Medico(String nome, String sobrenomes, Integer id, String especialidadeMedico) {
        super(nome, sobrenomes);
        this.id= id;
        this.especialidade = especialidadeMedico;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public Integer getId() {
        return id;
    }
}
