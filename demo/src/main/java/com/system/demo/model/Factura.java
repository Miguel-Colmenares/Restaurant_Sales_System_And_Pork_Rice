package com.system.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "factura")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFactura;

    @OneToOne
    @JoinColumn(name = "venta_id")
    private Venta venta;

    private LocalDateTime fechaEmision;

    @Column(length = 1000)
    private String detalle; 

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    private double total;

    public Factura() {}

    public Factura(Venta venta, LocalDateTime fechaEmision, String detalle, Usuario usuario, double total) {
        this.venta = venta;
        this.fechaEmision = fechaEmision;
        this.detalle = detalle;
        this.usuario = usuario;
        this.total = total;
    }

   
    public Long getIdFactura() { 
        return idFactura; }

    public void setIdFactura(Long idFactura) {
         this.idFactura = idFactura; }

    public Venta getVenta() { 
        return venta; }

    public void setVenta(Venta venta) { 
        this.venta = venta; }

    public LocalDateTime getFechaEmision() { 
        return fechaEmision; }

    public void setFechaEmision(LocalDateTime fechaEmision) {
         this.fechaEmision = fechaEmision; }

    public String getDetalle() { 
        return detalle; }

    public void setDetalle(String detalle) { 
        this.detalle = detalle; }

    public Usuario getUsuario() { 
        return usuario; }

    public void setUsuario(Usuario usuario) {
         this.usuario = usuario; }

    public double getTotal() { 
        return total; }

    public void setTotal(double total) { this.total = total; }
}
