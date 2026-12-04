package com.uce.pa2.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Categoria;
import com.uce.pa2.u2.pedidos.domain.model.Cliente;
import com.uce.pa2.u2.pedidos.domain.model.Pedido;

public interface CategoriaRepository {

    public void create(Categoria categoria);

    public Categoria read(Integer id);

    public void update(Categoria categoria);

    public void delete(Integer id);

    public Optional<Categoria> readByName(String nombre);

    public List<Categoria> readAll();

    public Optional<Categoria> readByNameNative(String nombre);

    public List<Categoria> readAllNative();

    public Optional<Categoria> readByNameNamed(String nombre);

}
