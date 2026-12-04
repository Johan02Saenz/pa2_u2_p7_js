package com.uce.pa2.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.MetodoPago;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MetodoPagoRepository implements PanacheRepositoryBase<MetodoPago, Integer> {
    public Optional<MetodoPago> readByName(String nombre) {
        return find("nombre = ?1", nombre).firstResultOptional();
    }

    public List<MetodoPago> readAll() {
        return listAll();
    }
}