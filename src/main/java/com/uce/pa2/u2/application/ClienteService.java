package com.uce.pa2.u2.application;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Cliente;
import com.uce.pa2.u2.pedidos.infraestructure.persistence.repository.ClienteRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepositoryImpl repo;

    public void guardar(Cliente cliente) {
        this.repo.create(cliente);
    }

    public Cliente buscarPorID(Integer id) {
        return this.repo.read(id);
    }

    public void actualizar(Cliente cliente) {
        this.repo.update(cliente);
    }

    public void eliminar(Integer id) {
        this.repo.delete(id);
    }

    public Optional<Cliente> buscarPorNombre(String nombre) {
        return this.repo.readByName(nombre);
    }

    public List<Cliente> buscarTodos() {
        return this.repo.readAll();

    }

    public Optional<Cliente> buscarPorNombreNative(String nombre) {
        return this.repo.readByNameNative(nombre);
    }

    public List<Cliente> buscarTodosNative() {
        return this.repo.readAllNative();
    }

    public Optional<Cliente> buscarPorNombreNamed(String nombre) {
        return this.repo.readByNameNamed(nombre);
    }

    public Optional<Cliente> buscarPorNombreNamedNative(String nombre) {
        return this.repo.readByNameNamedNative(nombre);
    }

}