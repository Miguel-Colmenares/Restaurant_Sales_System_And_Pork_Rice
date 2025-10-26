package com.system.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "venta_detalle")
public class VentaDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "venta_id")
    private Venta venta;

    private int cantidad;
    private double subtotal;

    public VentaDetalle() {}

    public VentaDetalle(Producto producto, Venta venta, int cantidad, double subtotal) {
        this.producto = producto;
        this.venta = venta;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }

    // Getters y Setters
    public Long getId() {
         return id; }

    public void setId(Long id) { 
        this.id = id; }

    public Producto getProducto() {
         return producto; }

    public void setProducto(Producto producto) { 
        this.producto = producto; }

    public Venta getVenta() { 
        return venta; }

    public void setVenta(Venta venta) { 
        this.venta = venta; }

    public int getCantidad() { 
        return cantidad; }

    public void setCantidad(int cantidad) { 
        this.cantidad = cantidad; }

    public double getSubtotal() { 
        return subtotal; }
        
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
}
