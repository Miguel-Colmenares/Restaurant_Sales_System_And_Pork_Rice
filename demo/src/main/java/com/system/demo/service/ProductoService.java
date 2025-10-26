package com.system.demo.service;

import com.system.demo.model.Producto;
import com.system.demo.Repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public Producto buscarPorNombre(String nombre) {
        return productoRepository.findByNombre(nombre).orElse(null);
    }

    public Producto actualizar(Producto producto) {
        return productoRepository.save(producto);
    }
}
