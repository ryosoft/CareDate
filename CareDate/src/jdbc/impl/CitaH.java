package jdbc.impl;

import model.Cita;

import java.util.List;

public interface CitaH {
    boolean agendarCita(Cita cita);
    boolean eliminarCita(int idCita);
    List<Cita> obtenerCitasPorPaciente(int idPacMed);
}
