package com.uce.pa2.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Empleado;

public interface EmpleadoRepository {

    public void create(Empleado empleado);

    public Empleado read(Integer id);

    public void update(Empleado empleado);

    public void delete(Integer id);

    public Optional<Empleado> readByName(String nombre);

    public List<Empleado> readAll();

    public Optional<Empleado> readByNameNative(String nombre);

    public List<Empleado> readAllNative();

    public Optional<Empleado> readByNameNamed(String nombre);

    public Optional<Empleado> readByNameNamedNative(String nombre);

}
