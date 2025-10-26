package com.system.demo.Repository;

import com.system.demo.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
    // Aquí puedes agregar queries específicas como findByFechaBetween(...) si las necesitas
}