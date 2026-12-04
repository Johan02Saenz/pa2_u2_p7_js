package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Cliente;
import com.uce.pa2.u2.pedidos.domain.repository.ClienteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public Cliente read(Integer id) {
        return this.entityManager.find(Cliente.class, id);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        this.entityManager.remove(this.read(id));
    }

    @Override
    public Optional<Cliente> readByName(String nombre) {
        TypedQuery<Cliente> query = this.entityManager
                .createQuery("select ct from Cliente ct where nombre =:clienteV", Cliente.class);
        query.setParameter("clienteV", nombre);
        Cliente ct = null;
        ct = !query.getResultList().isEmpty() ? query.getResultList().get(0) : null;
        return Optional.ofNullable(ct);
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager
                .createQuery("select ct from Cliente ct ", Cliente.class);
        return query.getResultList();
    }

    @Override
    public Optional<Cliente> readByNameNative(String nombre) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM Clientes c WHERE c.clt_nombre = :nombreV", Cliente.class);
        query.setParameter("nombreV", nombre);
        List<Cliente> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public List<Cliente> readAllNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM Clientes", Cliente.class);
        return query.getResultList();
    }

    @Override
    public Optional<Cliente> readByNameNamed(String nombre) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.searchByName", Cliente.class);
        query.setParameter("nombreVariable", nombre);
        List<Cliente> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public Optional<Cliente> readByNameNamedNative(String nombre) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.searchByNameNamedNative",
                Cliente.class);
        query.setParameter("nombreVariable", nombre);
        List<Cliente> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }
}