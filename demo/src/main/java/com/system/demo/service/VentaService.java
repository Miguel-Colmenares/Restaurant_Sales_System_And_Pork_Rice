package com.system.demo.service;
import com.system.demo.Repository.UsuarioRepository;
import com.system.demo.model.Usuario;
import com.system.demo.Repository.ProductoRepository;
import com.system.demo.Repository.VentaRepository;
import com.system.demo.Repository.VentaDetalleRepository;
import com.system.demo.model.Venta;
import com.system.demo.model.VentaDetalle;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VentaService {

    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private VentaRepository ventaRepository;
    @Autowired
    private VentaDetalleRepository detalleRepository;

    @Transactional
    public boolean confirmarVenta(Venta venta) {
        // Primero intentamos descontar stocks para cada detalle
        for (VentaDetalle det : venta.getProductos()) {
            int updated = productoRepository.decreaseStockIfAvailable(det.getProducto().getIdProducto(), det.getCantidad());
            if (updated == 0) {
                // No hay stock suficiente para este producto -> rollback automático por excepción o return false
                throw new RuntimeException("Stock insuficiente para producto: " + det.getProducto().getNombre());
            }
        }

        // Guardamos la venta y los detalles (CascadeType.ALL en Venta ya guarda los detalles)
        ventaRepository.save(venta);
        return true;
    }
}
