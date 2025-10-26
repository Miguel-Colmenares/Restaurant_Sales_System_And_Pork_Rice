package com.system.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "producto")
@Inheritance(strategy = InheritanceType.JOINED)
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProducto;

    private String nombre;
    private String descripcion;
    private int stock;
    private double precio;

    @OneToMany(mappedBy = "producto")
    private List<VentaDetalle> ventaDetalles;

    public Producto() {}

    public Producto(String nombre, String descripcion, int stock, double precio) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.stock = stock;
        this.precio = precio;
    }


    public Long getIdProducto() {
         return idProducto; }

    public void setIdProducto(Long idProducto) { 
        this.idProducto = idProducto; }

    public String getNombre() { 
        return nombre; }

    public void setNombre(String nombre) {
         this.nombre = nombre; }

    public String getDescripcion() {
         return descripcion; }

    public void setDescripcion(String descripcion) {
         this.descripcion = descripcion; }

    public int getStock() {
         return stock; }

    public void setStock(int stock) {
         this.stock = stock; }

    public double getPrecio() { 
        return precio; }

    public void setPrecio(double precio) {
         this.precio = precio; }
         
    public List<VentaDetalle> getVentaDetalles() { 
        return ventaDetalles; }
    public void setVentaDetalles(List<VentaDetalle> ventaDetalles) { this.ventaDetalles = ventaDetalles; }
}
