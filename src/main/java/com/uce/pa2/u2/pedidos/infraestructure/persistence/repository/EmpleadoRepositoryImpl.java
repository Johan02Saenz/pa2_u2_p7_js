package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Empleado;
import com.uce.pa2.u2.pedidos.domain.repository.EmpleadoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class EmpleadoRepositoryImpl implements EmpleadoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Empleado empleado) {
        this.entityManager.persist(empleado);
    }

    @Override
    public Empleado read(Integer id) {
        return this.entityManager.find(Empleado.class, id);
    }

    @Override
    public void update(Empleado empleado) {
        this.entityManager.merge(empleado);
    }

    @Override
    public void delete(Integer id) {
        this.entityManager.remove(this.read(id));
    }

    @Override
    public Optional<Empleado> readByName(String nombre) {
        TypedQuery<Empleado> query = this.entityManager
                .createQuery("select emp from Empleado emp where nombre =:empleadoV", Empleado.class);
        query.setParameter("empleadoV", nombre);
        Empleado emp = null;
        emp = !query.getResultList().isEmpty() ? query.getResultList().get(0) : null;
        return Optional.ofNullable(emp);
    }

    @Override
    public List<Empleado> readAll() {
        TypedQuery<Empleado> query = this.entityManager
                .createQuery("select ct from Empleado ct ", Empleado.class);
        return query.getResultList();
    }

    @Override
    public Optional<Empleado> readByNameNative(String nombre) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM Empleados c WHERE c.empl_nombre = :nombreV", Empleado.class);
        query.setParameter("nombreV", nombre);
        List<Empleado> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public List<Empleado> readAllNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM Empleados", Empleado.class);
        return query.getResultList();
    }

    @Override
    public Optional<Empleado> readByNameNamed(String nombre) {
        TypedQuery<Empleado> query = this.entityManager.createNamedQuery("Empleado.searchByName", Empleado.class);
        query.setParameter("nombreVariable", nombre);
        List<Empleado> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

    @Override
    public Optional<Empleado> readByNameNamedNative(String nombre) {
        TypedQuery<Empleado> query = this.entityManager.createNamedQuery("Empleado.searchByNameNamedNative",
                Empleado.class);
        query.setParameter("nombreVariable", nombre);
        List<Empleado> lista = query.getResultList();
        return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));
    }

}