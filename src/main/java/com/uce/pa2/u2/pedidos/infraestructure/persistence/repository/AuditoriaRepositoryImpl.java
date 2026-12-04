package com.uce.pa2.u2.pedidos.infraestructure.persistence.repository;

import com.uce.pa2.u2.pedidos.domain.model.Auditoria;
import com.uce.pa2.u2.pedidos.domain.repository.AuditoriaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional 
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }

}
