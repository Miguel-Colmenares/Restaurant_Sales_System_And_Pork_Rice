package com.system.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "venta")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVenta;

    private LocalDateTime fecha;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL)
    private List<VentaDetalle> productos;

    @OneToOne(mappedBy = "venta", cascade = CascadeType.ALL)
    private Factura factura;

    private double total;

    public Venta() {}

    public Venta(LocalDateTime fecha, Usuario usuario, List<VentaDetalle> productos, double total) {
        this.fecha = fecha;
        this.usuario = usuario;
        this.productos = productos;
        this.total = total;
    }

   
    public Long getIdVenta() {
         return idVenta; }

    public void setIdVenta(Long idVenta) {
         this.idVenta = idVenta; }

    public LocalDateTime getFecha() { 
        return fecha; }

    public void setFecha(LocalDateTime fecha) {
         this.fecha = fecha; }

    public Usuario getUsuario() { 
        return usuario; }

    public void setUsuario(Usuario usuario) { 
        this.usuario = usuario; }

    public List<VentaDetalle> getProductos() {
         return productos; }

    public void setProductos(List<VentaDetalle> productos) { 
        this.productos = productos; }

    public Factura getFactura() {
         return factura; }

    public void setFactura(Factura factura) {
         this.factura = factura; }
         
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
