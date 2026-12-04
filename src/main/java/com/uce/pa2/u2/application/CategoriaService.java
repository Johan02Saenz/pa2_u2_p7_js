package com.uce.pa2.u2.application;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Categoria;
import com.uce.pa2.u2.pedidos.domain.model.Cliente;
import com.uce.pa2.u2.pedidos.infraestructure.persistence.repository.CategoriaRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CategoriaService {

    @Inject
    private CategoriaRepositoryImpl repo;

    public void guardar(Categoria categoria) {
        this.repo.create(categoria);
    }

    public Categoria buscarPorID(Integer id) {
        return this.repo.read(id);
    }

    public void actualizar(Categoria categoria) {
        this.repo.update(categoria);
    }

    public void eliminar(Integer id) {
        this.repo.delete(id);
    }

    public Optional<Categoria> buscarPorNombre(String nombre) {
        return this.repo.readByName(nombre);
    }

    public List<Categoria> buscarTodos() {
        return this.repo.readAll();
    }

    public Optional<Categoria> buscarPorNombreNative(String nombre) {
        return this.repo.readByNameNative(nombre);
    }

    public List<Categoria> buscarTodosNative() {
        return this.repo.readAllNative();
    }

    public Optional<Categoria> buscarPorNombreNamed(String nombre) {
        return this.repo.readByNameNamed(nombre);
    }

    public Optional<Categoria> buscarPorNombreNamedNative(String nombre) {
        return this.repo.readByNameNamedNative(nombre);
    }

}
