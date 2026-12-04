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

                System.out.println("================ NAMED QUERY ================");

                System.out.println("[Cliente named] por nombre: "
                                + this.clienteService.buscarPorNombreNamed("Ernesto").map(Cliente::getNombre)
                                                .orElse("No encontrado"));

                System.out.println("[Empleado named] por nombre: "
                                + this.empleadoService.buscarPorNombreNamed("Alexis").map(Empleado::getNombre)
                                                .orElse("No encontrado"));

                System.out.println("[Categoria named] por nombre: "
                                + this.categoriaService.buscarPorNombreNamed("Electronica").map(Categoria::getNombre)
                                                .orElse("No encontrada"));

                System.out.println("[Producto named] por nombre: "
                                + this.productoService.buscarPorNombreNamed("Audifonos Soundcore q11i")
                                                .map(Producto::getNombre).orElse("No encontrado"));

                System.out.println("[MetodoPago named] por nombre: "
                                + this.metodoPagosService.buscarPorNombreNamed("Efectivo").map(MetodoPago::getNombre)
                                                .orElse("No encontrado"));
                return 0;
        }

}
