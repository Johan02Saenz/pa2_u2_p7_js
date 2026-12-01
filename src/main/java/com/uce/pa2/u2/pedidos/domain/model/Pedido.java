package com.uce.pa2.u2.pedidos.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "Pedidos")
@NamedQueries({
        @NamedQuery(name = "Pedido.searchByNumber", query = "Select p from Pedido p WHERE p.numero = :numeroVariable"),
        @NamedQuery(name = "Pedido.searchByProduct", query = "Select p from Pedido p WHERE p.producto = :productVariable")
})

@NamedNativeQueries({
        @NamedNativeQuery(name = "Pedido.searchByNumberNamedNative", query = "Select * from Pedidos p WHERE p.pdd_numero = :numeroVariable", resultClass = Pedido.class),
        @NamedNativeQuery(name = "Pedido.searchByProductNamedNative", query = "Select * from Pedidos p WHERE p.pdd_producto = :productVariable", resultClass = Pedido.class)

})
public class Pedido {
    @Id
    @SequenceGenerator(name = "pedido_seq", sequenceName = "pedido_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pedido_seq")
    @Column(name = "pdd_id")
    private Integer id;
    @Column(name = "pdd_producto")
    private String producto;
    @Column(name = "pdd_precio")
    private Double precio;
    @Column(name = "pdd_fecha")
    private LocalDateTime fecha;
    @Column(name = "pdd_numero")
    private String numero;

    public Pedido() {
    }

    public Pedido(String producto, Double precio, LocalDateTime fecha) {
        this.producto = producto;
        this.precio = precio;
        this.fecha = fecha;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido{");
        sb.append("id=").append(id);
        sb.append(", producto=").append(producto);
        sb.append(", precio=").append(precio);
        sb.append(", fecha=").append(fecha);
        sb.append(", numero=").append(numero);
        sb.append('}');
        return sb.toString();
    }

}
