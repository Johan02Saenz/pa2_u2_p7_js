package com.uce.pa2.u2;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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
        Empleado empl2 = this.empleadoService.buscarPorID(1);
        System.out.println("[Empleado encontrado]" + empl2.toString());
        empl2.setCargo("TI");
        this.empleadoService.actualizar(empl2);
        this.empleadoService.eliminar(1);

        System.out.println("------------------------------------------------------------------");
        Cliente ct = new Cliente();
        ct.setDireccion("Calderon");
        ct.setEmail("ernesto@gmail.com");
        ct.setNombre("Ernesto");
        ct.setTelefono("12234567890");
        this.clienteService.guardar(ct);
        Cliente ct2 = this.clienteService.buscarPorID(1);
        System.out.println("[Cliente encontrado]" + ct2.toString());
        ct2.setDireccion("Quito");
        this.clienteService.actualizar(ct2);
        this.clienteService.eliminar(1);

        System.out.println("------------------------------------------------------------------");
        Categoria ctg = new Categoria();
        ctg.setActiva(true);
        ctg.setDescripcion("null");
        ctg.setNombre("Electronica");
        ctg.setOrden(2);
        this.categoriaService.guardar(ctg);
        Categoria ctg2 = this.categoriaService.buscarPorID(1);
        System.out.println("[Categoria encontrada]" + ctg2.toString());
        ctg2.setActiva(false);
        this.categoriaService.actualizar(ctg2);
        this.categoriaService.eliminar(1);

        System.out.println("------------------------------------------------------------------");
        Producto prd = new Producto();
        prd.setCategoriaId(3);
        prd.setNombre("Audifonos Soundcore q11i");
        prd.setStock(2);
        prd.setPrecio(35.00);
        this.productoService.guardar(prd);
        Producto prd2 = this.productoService.buscarPorID((long) 1);
        System.out.println("[Producto encontrado]" + prd2.toString());
        prd2.setPrecio(45.00);
        this.productoService.actualizar(prd2);
        prd = this.productoService.buscarPorID((long) 1);
        System.out.println("[Producto actualizado]" + prd.toString());
        this.productoService.eliminar((long) 1);

        System.out.println("------------------------------------------------------------------");
        MetodoPago mt = new MetodoPago();
        mt.setActivo(true);
        mt.setComision(new BigDecimal(4));
        mt.setDescripcion("Descripcion");
        mt.setNombre("Efectivo");
        this.metodoPagosService.guardar(mt);
        MetodoPago mt2 = this.metodoPagosService.buscarPorID(1);
        System.out.println("[MEtodo Pago encontrado]" + mt2.toString());
        mt2.setDescripcion("Descripcion del pago");
        this.metodoPagosService.actualizar(mt2);
        mt = this.metodoPagosService.buscarPorID(1);
        System.out.println("[MEtodo Pago actualizado]" + mt.toString());
        this.metodoPagosService.eliminar(1);

        return 0;
    }

}
