package com.system.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "producto_lechona")
public class ProductoLechona extends Producto {

    private String pesoCantidad;

    public ProductoLechona() {}

    public ProductoLechona(String nombre, String descripcion, int stock, double precio, String pesoCantidad) {
        super(nombre, descripcion, stock, precio);
        this.pesoCantidad = pesoCantidad;
    }

    public String getPesoCantidad() { return pesoCantidad; }
    public void setPesoCantidad(String pesoCantidad) { this.pesoCantidad = pesoCantidad; }
}
