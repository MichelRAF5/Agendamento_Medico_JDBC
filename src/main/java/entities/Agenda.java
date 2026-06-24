package entities;

import java.sql.Time;
import java.util.Date;

public class Agenda {
    private Integer id;
    private Date data;
    private Time horario;

    public Agenda(Integer id, Date data, Time horario) {
        this.id = id;
        this.data = data;
        this.horario = horario;
    }

    public Integer getId() {
        return id;
    }

    public Date getData() {
        return data;
    }

    public Time getHorario() {
        return horario;
    }

    @Override
    public String toString() {
        return data + " | " + horario;
    }
}
