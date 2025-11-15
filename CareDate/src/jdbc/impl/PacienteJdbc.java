package jdbc.impl;


import model.Direccion;
import model.Paciente;

import java.util.List;

public interface PacienteJdbc {
    List<Paciente> findAll();
    boolean save (Paciente paciente);
    Paciente findById (Integer id);
}
