package com.uce.pa2.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.MetodoPago;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class MetodoPagoRepository implements PanacheRepositoryBase<MetodoPago, Integer> {
    public Optional<MetodoPago> readByName(String nombre) {
        return find("nombre = ?1", nombre).firstResultOptional();
    }

    public List<MetodoPago> readAll() {
        return listAll();
    }

    public Optional<MetodoPago> readByNameNative(String nombre) {
        Query query = getEntityManager().createNativeQuery(
                "SELECT * FROM MetodoPagos m WHERE m.mtpg_nombre = :nombreV", MetodoPago.class);
        query.setParameter("nombreV", nombre);
        List<MetodoPago> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    public List<MetodoPago> readAllNative() {
        Query query = getEntityManager().createNativeQuery("SELECT * FROM MetodoPagos", MetodoPago.class);
        return query.getResultList();
    }

    public Optional<MetodoPago> readByNameNamed(String nombre) {
        return find("#MetodoPago.searchByName", Parameters.with("nombreVariable", nombre)).firstResultOptional();
    }

    public Optional<MetodoPago> readByNameNamedNative(String nombre) {
        TypedQuery<MetodoPago> query = getEntityManager().createNamedQuery("MetodoPago.searchByNameNamedNative",
                MetodoPago.class);
        query.setParameter("nombreVariable", nombre);
        List<MetodoPago> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }
}