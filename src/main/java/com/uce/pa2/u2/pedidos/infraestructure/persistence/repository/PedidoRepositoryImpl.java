package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.persistence.Query;

import com.uce.pa2.u2.pedidos.domain.model.Pedido;
import com.uce.pa2.u2.pedidos.domain.repository.PedidoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public Optional<Pedido> read(Integer id) {
        return Optional.ofNullable(this.entityManager.find(Pedido.class, id));
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pedido> readByNumber(String numero) {
        // Implementacion de la interfaz TypeQuery
        // this.EntityManager.createQuery("Consulta JPQL", Clase con la que trabaja)

        TypedQuery<Pedido> query = this.entityManager.createQuery(
                "SELECT p FROM Pedido p WHERE p.numero = :numeroVariable",
                Pedido.class);
        query.setParameter("numeroVariable", numero);
        Pedido p = null;
        p = query.getResultList().isEmpty() ? query.getResultList().get(0) : null;
        return Optional.ofNullable(p);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> myQuery = this.entityManager.createQuery("SELECT p FROM Pedido p", Pedido.class);
        return myQuery.getResultList();
    }

    @Override
    public Optional<Pedido> readByNumberNative(String numero) {
        Query myquery = this.entityManager
                .createNativeQuery("Select * from pedidos p WHERE p.pdd_numero=:numeroVariable", Pedido.class);
        myquery.setParameter("numeroVariable", numero);
        Pedido p = (Pedido) myquery.getSingleResult();

        return Optional.ofNullable(p);
    }

    @Override
    public List<Pedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery("SELECT * FROM pedidos", Pedido.class);
        return myQuery.getResultList();

    }

    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery myQuery = this.entityManager.createNamedQuery("Pedido.searchByNumber", Pedido.class);
        myQuery.setParameter("numeroVariable", numero);
        Pedido p;
        p = !myQuery.getResultList().isEmpty() ? (Pedido) myQuery.getResultList().get(0) : null;
        return Optional.ofNullable(p);
    }

    @Override
    public Optional<Pedido> readByProductNamed(String product) {
        TypedQuery myQuery = this.entityManager.createNamedQuery("Pedido.searchByProduct", Pedido.class);
        myQuery.setParameter("productVariable", product);
        Pedido p;
        p = !myQuery.getResultList().isEmpty() ? (Pedido) myQuery.getResultList().get(0) : null;
        return Optional.ofNullable(p);
    }

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
        TypedQuery myQuery = this.entityManager.createNamedQuery("Pedido.searchByNumberNamedNative", Pedido.class);
        myQuery.setParameter("numeroVariable", numero);
        Pedido p;
        p = !myQuery.getResultList().isEmpty() ? (Pedido) myQuery.getResultList().get(0) : null;
        return Optional.ofNullable(p);

    }

    @Override
    public Optional<Pedido> readByProductNamedNative(String product) {
        TypedQuery myQuery = this.entityManager.createNamedQuery("Pedido.searchByProductNamedNative", Pedido.class);
        myQuery.setParameter("productVariable", product);
        Pedido p;
        p = !myQuery.getResultList().isEmpty() ? (Pedido) myQuery.getResultList().get(0) : null;
        return Optional.ofNullable(p);
    }

    @Override
    public Optional<Pedido> readByNumberCriteria(String numeroParametro) {
        // 1. Clase encargada de construir la consulta
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        // 2. definir el resultado de la consulta
        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);
        // 3. Definir la tabla a la que se consultara
        Root<Pedido> entidad = myQuery.from(Pedido.class);// trabaja con las clases
        // 4. definimos las condiciones de la consulta
        // cada condicion es un predicate que puede ser and u or
        Predicate condicion = myBuilder.equal(entidad.get("numero"), numeroParametro);
        // 5. definimos el select
        myQuery.select(entidad).where(condicion);

        // 6.ejecucion
        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
        Pedido p;
        p = !query.getResultList().isEmpty() ? (Pedido) query.getResultList().get(0) : null;
        return Optional.ofNullable(p);

    }

    @Override
    public List<Pedido> readAllFiltros(String numero, String producto, Double precio) {
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);
        Root<Pedido> entidad = myQuery.from(Pedido.class);
        List<Predicate> condiciones = new ArrayList<>();
        if (numero != null) {
            Predicate condNumero = myBuilder.equal(entidad.get("numero"), numero);
            condiciones.add(condNumero);
        }
        if (producto != null) {
            Predicate condProducto = myBuilder.like(entidad.get("producto"), "%" + producto + "%");
            condiciones.add(condProducto);
        }
        if (precio != null){
        Predicate condPrecio = myBuilder.greaterThanOrEqualTo(entidad.get("precio"), precio);
        condiciones.add(condPrecio);
        }
        myQuery.select(entidad).where(condiciones);

        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
        return query.getResultList();

    }

}