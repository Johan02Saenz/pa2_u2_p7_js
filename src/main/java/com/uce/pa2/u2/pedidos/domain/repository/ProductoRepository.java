package com.uce.pa2.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Producto;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductoRepository implements PanacheRepository<Producto> {

    public Optional<Producto> readByName(String nombre) {
        return find("nombre = ?1", nombre).firstResultOptional();
    }

    public List<Producto> readAll() {
        return listAll();
    }

}