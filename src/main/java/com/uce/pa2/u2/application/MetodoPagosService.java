package com.uce.pa2.u2.application;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Cliente;
import com.uce.pa2.u2.pedidos.domain.model.MetodoPago;
import com.uce.pa2.u2.pedidos.domain.model.Producto;
import com.uce.pa2.u2.pedidos.domain.repository.MetodoPagoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MetodoPagosService {

    @Inject
    private MetodoPagoRepository repo;

    public void guardar(MetodoPago metodoPago) {
        this.repo.persist(metodoPago);
    }

    public MetodoPago buscarPorID(Integer id) {
        return this.repo.findById(id);
    }

    public void actualizar(MetodoPago metodoPago) {
        MetodoPago m = this.repo.findById(metodoPago.getId());
        m.setDescripcion(metodoPago.getDescripcion());
        m.setComision(metodoPago.getComision());
        m.setActivo(metodoPago.getActivo());

    }

    public void eliminar(Integer id) {
        this.repo.deleteById(id);
    }

    public Optional<MetodoPago> buscarPorNombre(String nombre) {
        return this.repo.readByName(nombre);
    }

    public List<MetodoPago> buscarTodos() {
        return this.repo.readAll();
    }

    public Optional<MetodoPago> buscarPorNombreNative(String string) {
        return this.repo.readByNameNative(string);
    }

    public List<MetodoPago> buscarTodosNative() {
        return this.repo.readAllNative();
    }
    
    public Optional<MetodoPago> buscarPorNombreNamed(String nombre) {
     return this.repo.readByNameNamed(nombre);
    }

    public Optional<MetodoPago> buscarPorNombreNamedNative(String string) {
        return this.repo.readByNameNamedNative(string);
    }

}