package com.uce.pa2.u2.application;

import java.util.List;
import java.util.Optional;

import com.uce.pa2.u2.pedidos.domain.model.Pedido;
import com.uce.pa2.u2.pedidos.infraestructure.persistence.Interceptor.MedirTiempo;
import com.uce.pa2.u2.pedidos.infraestructure.persistence.repository.PedidoRepositoryImpl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepositoryImpl repo;

    public void guardar(Pedido pedido) {
        this.repo.create(pedido);
    }

    public Optional<Pedido> buscarPorID(Integer id) {
        return this.repo.read(id);
    }

    public void actualizar(Pedido pedido) {
        this.repo.update(pedido);
    }

    public void eliminar(Integer id) {
        this.repo.delete(id);
    }

    @MedirTiempo
    public Optional<Pedido> buscarPorNumero(String numero) {
        return this.repo.readByNumber(numero);
    }

    public List<Pedido> buscarTodos() {
        return this.repo.readAll();
    }

    public Optional<Pedido> buscarPorNumeroNative(String numero) {
        return this.repo.readByNumberNative(numero);
    }

    public List<Pedido> buscarTodosNative() {
        return this.repo.readAllNative();
    }
  @MedirTiempo
    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.repo.readByNumberNamed(numero);
    }

    public Optional<Pedido> buscarPorProductoNamed(String producto) {
        return this.repo.readByProductNamed(producto);
    }

  
    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.repo.readByNumberNamedNative(numero);
    }

    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.repo.readByProductNamedNative(producto);
    }

    public Optional<Pedido> buscarPorNumeroCriteria(String numero) {
        return this.repo.readByNumberCriteria(numero);

    }
  @MedirTiempo
    public List<Pedido> buscarTodosFiltros(String numero, String producto, Double precio) {
        return this.repo.readAllFiltros(numero, producto, precio);
    }
}
