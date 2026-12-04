package com.uce.pa2.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;
import com.uce.pa2.u2.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    public void create(Cliente cliente);

    public Cliente read(Integer id);

    public void update(Cliente cliente);

    public void delete(Integer id);

    public Optional<Cliente> readByName(String nombre);

    public List<Cliente> readAll();

    public Optional<Cliente> readByNameNative(String nombre);

    public List<Cliente> readAllNative();

    public Optional<Cliente> readByNameNamed(String nombre);

    public Optional<Cliente> readByNameNamedNative(String nombre);

}
