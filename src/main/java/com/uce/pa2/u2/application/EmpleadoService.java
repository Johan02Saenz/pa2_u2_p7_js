package com.uce.pa2.u2.application;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Empleado;
import com.uce.pa2.u2.pedidos.infraestructure.persistence.repository.EmpleadoRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EmpleadoService {
    @Inject
    private EmpleadoRepositoryImpl repo;

    public void guardar(Empleado empleado) {
        this.repo.create(empleado);
    }

    public Empleado buscarPorID(Integer id) {
        return this.repo.read(id);
    }

    public void actualizar(Empleado empleado) {
        this.repo.update(empleado);
    }

    public void eliminar(Integer id) {
        this.repo.delete(id);
    }

    public Optional<Empleado> buscarPorNombre(String nombre) {
        return this.repo.readByName(nombre);
    }

    public List<Empleado> buscarTodos() {
        return this.repo.readAll();
    }

    public Optional<Empleado> buscarPorNombreNative(String nombre) {
        return this.repo.readByNameNative(nombre);
    }

    public List<Empleado> buscarTodosNative() {
        return this.repo.readAllNative();
    }

    public Optional<Empleado> buscarPorNombreNamed(String nombre) {
        return this.repo.readByNameNamed(nombre);
    }

    public Optional<Empleado> buscarPorNombreNamedNative(String nombre) {
        return this.repo.readByNameNamedNative(nombre);
    }

}
