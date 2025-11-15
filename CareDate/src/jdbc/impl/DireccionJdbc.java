package jdbc.impl;

import model.Direccion;

import java.util.List;

public interface DireccionJdbc {
    List<Direccion> findAll();
    boolean save(Direccion direccion);
    Direccion findById(Integer id);
}
