package com.uce.pa2.u2;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Locale.Category;

import com.uce.pa2.u2.application.CategoriaService;
import com.uce.pa2.u2.application.ClienteService;
import com.uce.pa2.u2.application.EmpleadoService;
import com.uce.pa2.u2.application.MetodoPagosService;
import com.uce.pa2.u2.application.ProductoService;
import com.uce.pa2.u2.pedidos.domain.model.Categoria;
import com.uce.pa2.u2.pedidos.domain.model.Cliente;
import com.uce.pa2.u2.pedidos.domain.model.Empleado;
import com.uce.pa2.u2.pedidos.domain.model.MetodoPago;
import com.uce.pa2.u2.pedidos.domain.model.Producto;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private EmpleadoService empleadoService;
    @Inject
    private ClienteService clienteService;
    @Inject
    private CategoriaService categoriaService;

    @Inject
    private ProductoService productoService;
    @Inject
    private MetodoPagosService metodoPagosService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("[Main] Funciono");
        System.out.println("------------------------------------------------------------------");
        Empleado empl = new Empleado();
        empl.setActivo(true);
        empl.setCargo("Administrativo");
        empl.setNombre("Alexis");
        empl.setTelefono("1234567890");
        this.empleadoService.guardar(empl);

        System.out.println("------------------------------------------------------------------");
        Cliente ct = new Cliente();
        ct.setDireccion("Calderon");
        ct.setEmail("ernesto@gmail.com");
        ct.setNombre("Ernesto");
        ct.setTelefono("12234567890");
        this.clienteService.guardar(ct);

        System.out.println("------------------------------------------------------------------");
        Categoria ctg = new Categoria();
        ctg.setActiva(true);
        ctg.setDescripcion("null");
        ctg.setNombre("Electronica");
        ctg.setOrden(2);
        this.categoriaService.guardar(ctg);

        System.out.println("------------------------------------------------------------------");
        Producto prd = new Producto();
        prd.setCategoriaId(3);
        prd.setNombre("Audifonos Soundcore q11i");
        prd.setStock(2);
        prd.setPrecio(35.00);
        this.productoService.guardar(prd);

        System.out.println("------------------------------------------------------------------");
        MetodoPago mt = new MetodoPago();
        mt.setActivo(true);
        mt.setComision(new BigDecimal(4));
        mt.setDescripcion("Descripcion");
        mt.setNombre("Efectivo");
        this.metodoPagosService.guardar(mt);

        System.out.println("================ JPQL ================");

        // Cliente
        Optional<Cliente> cliente = this.clienteService.buscarPorNombre("Ernesto");
        cliente.ifPresentOrElse(
                c -> System.out.println("[Cliente JPQL] " + c.getId() + " - " + c.getNombre() + " - " + c.getEmail()),
                () -> System.out.println("[Cliente JPQL] No encontrado"));
        List<Cliente> clientes = this.clienteService.buscarTodos();
        System.out.println("[Cliente JPQL] Total: " + clientes.size());
        clientes.forEach(c -> System.out.println("   " + c.getId() + " - " + c.getNombre()));

        // Empleado
        Optional<Empleado> empleado = this.empleadoService.buscarPorNombre("Alexis");
        empleado.ifPresentOrElse(
                e -> System.out.println("[Empleado JPQL] " + e.getId() + " - " + e.getNombre() + " - " + e.getCargo()),
                () -> System.out.println("[Empleado JPQL] No encontrado"));
        List<Empleado> empleados = this.empleadoService.buscarTodos();
        System.out.println("[Empleado JPQL] Total: " + empleados.size());
        empleados.forEach(e -> System.out.println("   " + e.getId() + " - " + e.getNombre()));

        // Categoria
        Optional<Categoria> categoria = this.categoriaService.buscarPorNombre("Electronica");
        categoria.ifPresentOrElse(
                c -> System.out
                        .println("[Categoria JPQL] " + c.getId() + " - " + c.getNombre() + " - orden " + c.getOrden()),
                () -> System.out.println("[Categoria JPQL] No encontrada"));
        List<Categoria> categorias = this.categoriaService.buscarTodos();
        System.out.println("[Categoria JPQL] Total: " + categorias.size());
        categorias.forEach(c -> System.out.println("   " + c.getId() + " - " + c.getNombre()));

        // Producto (Panache)
        Optional<Producto> producto = this.productoService.buscarPorNombre("Audifonos Soundcore q11i");
        producto.ifPresentOrElse(
                p -> System.out
                        .println("[Producto JPQL] " + p.getId() + " - " + p.getNombre() + " - $" + p.getPrecio()),
                () -> System.out.println("[Producto JPQL] No encontrado"));
        List<Producto> productos = this.productoService.buscarTodos();
        System.out.println("[Producto JPQL] Total: " + productos.size());
        productos.forEach(p -> System.out.println("   " + p.getId() + " - " + p.getNombre()));

        // MetodoPago (Panache)
        Optional<MetodoPago> metodo = this.metodoPagosService.buscarPorNombre("Efectivo");
        metodo.ifPresentOrElse(
                m -> System.out.println(
                        "[MetodoPago JPQL] " + m.getId() + " - " + m.getNombre() + " - comision " + m.getComision()),
                () -> System.out.println("[MetodoPago JPQL] No encontrado"));
        List<MetodoPago> metodos = this.metodoPagosService.buscarTodos();
        System.out.println("[MetodoPago JPQL] Total: " + metodos.size());
        metodos.forEach(m -> System.out.println("   " + m.getId() + " - " + m.getNombre()));
        return 0;
    }

}
