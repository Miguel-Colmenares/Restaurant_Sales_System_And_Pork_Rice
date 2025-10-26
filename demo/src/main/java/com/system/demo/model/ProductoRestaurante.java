package com.system.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "producto_restaurante")
public class ProductoRestaurante extends Producto {

    private String tipo;

    @ElementCollection
    private List<String> acompañamientos;

    public ProductoRestaurante() {}

    public ProductoRestaurante(String nombre, String descripcion, int stock, double precio, String tipo, List<String> acompañamientos) {
        super(nombre, descripcion, stock, precio);
        this.tipo = tipo;
        this.acompañamientos = acompañamientos;
    }

    public String getTipo() { 
        return tipo; }

    public void setTipo(String tipo) { 
        this.tipo = tipo; }

    public List<String> getAcompañamientos() { 
        return acompañamientos; }
        
    public void setAcompañamientos(List<String> acompañamientos) { 
        this.acompañamientos = acompañamientos; }
}

