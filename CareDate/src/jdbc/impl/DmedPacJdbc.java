package jdbc.impl;


import model.DatosMedPac;

import java.util.List;

public interface DmedPacJdbc {
    List<DatosMedPac> findAll();
    boolean save (DatosMedPac datosMedPac, int idPaciente);
    boolean update (DatosMedPac datosMedPac);
    boolean delete (DatosMedPac datosMedPac);
    DatosMedPac findById (Integer id);
}
