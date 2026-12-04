package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Categoria;
import com.uce.pa2.u2.pedidos.domain.repository.CategoriaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class CategoriaRepositoryImpl implements CategoriaRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Categoria categoria) {
        this.entityManager.persist(categoria);
    }

    @Override
    public Categoria read(Integer id) {
        return this.entityManager.find(Categoria.class, id);
    }

    @Override
    public void update(Categoria categoria) {
        this.entityManager.merge(categoria);
    }

    @Override
    public void delete(Integer id) {
        this.entityManager.remove(this.read(id));
    }

    @Override
    public Optional<Categoria> readByName(String name) {
        TypedQuery<Categoria> query = this.entityManager
                .createQuery("select ct from Categoria ct where nombre =:categoriaV", Categoria.class);
        query.setParameter("categoriaV", name);
        Categoria ct = null;
        ct = !query.getResultList().isEmpty() ? query.getResultList().get(0) : null;
        return Optional.ofNullable(ct);
    }

    @Override
    public List<Categoria> readAll() {
        TypedQuery<Categoria> query = this.entityManager
                .createQuery("select ct from Categoria ct ", Categoria.class);
        return query.getResultList();
    }

    @Override
    public Optional<Categoria> readByNameNative(String nombre) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM Categorias c WHERE c.ctg_nombre = :nombreV", Categoria.class);
        query.setParameter("nombreV", nombre);
        List<Categoria> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public List<Categoria> readAllNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM Categorias", Categoria.class);
        return query.getResultList();
    }

    @Override
    public Optional<Categoria> readByNameNamed(String nombre) {
        TypedQuery<Categoria> query = this.entityManager.createNamedQuery("Categoria.searchByName", Categoria.class);
        query.setParameter("nombreVariable", nombre);
        List<Categoria> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public Optional<Categoria> readByNameNamedNative(String nombre) {
        TypedQuery<Categoria> query = this.entityManager.createNamedQuery("Categoria.searchByNameNamedNative",
                Categoria.class);
        query.setParameter("nombreVariable", nombre);
        List<Categoria> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }
}