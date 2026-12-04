package com.uce.pa2.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Producto;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ProductoRepository implements PanacheRepository<Producto> {

    public Optional<Producto> readByName(String nombre) {
        return find("nombre = ?1", nombre).firstResultOptional();
    }

    public List<Producto> readAll() {
        return listAll();
    }

    public Optional<Producto> readByNameNative(String nombre) {
        Query query = getEntityManager().createNativeQuery(
                "SELECT * FROM Productos p WHERE p.prdt_nombre = :nombreV", Producto.class);
        query.setParameter("nombreV", nombre);
        List<Producto> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    public List<Producto> readAllNative() {
        Query query = getEntityManager().createNativeQuery("SELECT * FROM Productos", Producto.class);
        return query.getResultList();
    }

    public Optional<Producto> readByNameNamed(String nombre) {
        return find("#Producto.searchByName", Parameters.with("nombreVariable", nombre)).firstResultOptional();
    }

    public Optional<Producto> readByNameNamedNative(String nombre) {
        TypedQuery<Producto> query = getEntityManager().createNamedQuery("Producto.searchByNameNamedNative",
                Producto.class);
        query.setParameter("nombreVariable", nombre);
        List<Producto> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

}