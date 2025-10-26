package com.system.demo;
import com.system.demo.model.Producto;
import com.system.demo.model.ProductoLechona;
import com.system.demo.model.ProductoRestaurante;
import com.system.demo.Repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Component
public class DatosIniciales implements CommandLineRunner {

    private final ProductoRepository productoRepository;

    public DatosIniciales(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Verificamos si ya hay productos
        if(productoRepository.count() == 0) {
            // Lechonas
            ProductoLechona lechonaPequeña = new ProductoLechona("Lechona Pequeña", "Porción pequeña", 10, 10000, "250g");
            ProductoLechona lechonaGrande = new ProductoLechona("Lechona Grande", "Porción grande", 5, 20000, "500g");

            // Restaurante
            ProductoRestaurante corriente = new ProductoRestaurante("Corriente", "Plato del día", 20, 12000, "Corriente", null);
            ProductoRestaurante sancocho = new ProductoRestaurante("Sancocho", "Sopa tradicional", 15, 18000, "Sopa", null);

            // Bebidas
            Producto gaseosa = new Producto("Gaseosa 1.5L", "Botella grande", 30, 8000);
            Producto te = new Producto("Te", "Botella mediana", 25, 4000);

            productoRepository.saveAll(Arrays.asList(lechonaPequeña, lechonaGrande, corriente, sancocho, gaseosa, te));
        }
    }
}