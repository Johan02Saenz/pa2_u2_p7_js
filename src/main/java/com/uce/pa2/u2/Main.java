package com.uce.pa2.u2;

import java.time.LocalDateTime;

import com.uce.pa2.u2.application.PedidoService;
import com.uce.pa2.u2.pedidos.domain.model.Pedido;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("[Main] Funciono");
        Pedido p1 = new Pedido();
        p1.setFecha(LocalDateTime.now());
        p1.setProducto("Audifonos Soundcore q11i");
        p1.setPrecio(35.00);
        p1.setNumero("abcdfd");

        this.pedidoService.buscarTodosFiltros("abcdfd", "Audifonos", 30.0).forEach(System.out::println);
        this.pedidoService.buscarTodosFiltros(null, "Audifonos", 30.0).forEach(System.out::println);
        this.pedidoService.buscarTodosFiltros(null, null, 30.0).forEach(System.out::println);
        this.pedidoService.buscarTodosFiltros(null, null, null).forEach(System.out::println);

        System.out.println("Test de subida");
        return 0;
    }

}
