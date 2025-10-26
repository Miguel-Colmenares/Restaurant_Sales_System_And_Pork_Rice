package com.system.demo.Repository;

import com.system.demo.model.VentaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaDetalleRepository extends JpaRepository<VentaDetalle, Long> {
    // métodos personalizados si los necesitas (p.ej. buscar por venta)
}
