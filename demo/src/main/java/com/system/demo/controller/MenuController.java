package com.system.demo.controller;

import com.system.demo.model.*;
import com.system.demo.service.ProductoService;
import com.system.demo.service.VentaService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class MenuController {

    @FXML
    private TableView<Producto> tablaVenta;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, Double> colPrecio;

    @FXML
    private TableColumn<Producto, Integer> colCantidad;

    @FXML
    private TableColumn<Producto, Double> colSubtotal;

    @FXML
    private Label lblTotal;

    @FXML
    private TextField txtCantidad;

    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
    private double total = 0;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private VentaService ventaService;

    private Usuario usuarioActual;

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colSubtotal.setCellValueFactory(cellData -> {
            Producto p = cellData.getValue();
            return new javafx.beans.property.SimpleDoubleProperty(p.getPrecio() * p.getStock()).asObject();
        });

        tablaVenta.setItems(listaProductos);
    }

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
    }

    // ==================== BOTONES DE PRODUCTOS ====================
    @FXML public void agregarLechonaPequena() { agregarProducto(new ProductoLechona("Lechona Pequeña", "Porción pequeña", 10, 10000, "250g")); }
    @FXML public void agregarLechonaPersonal() { agregarProducto(new ProductoLechona("Lechona Personal", "Porción personal", 10, 12000, "300g")); }
    @FXML public void agregarLechonaMediana() { agregarProducto(new ProductoLechona("Lechona Mediana", "Porción mediana", 10, 15000, "400g")); }
    @FXML public void agregarLechonaGrande() { agregarProducto(new ProductoLechona("Lechona Grande", "Porción grande", 10, 20000, "500g")); }
    @FXML public void agregarHayaca() { agregarProducto(new ProductoLechona("Hayaca", "Porción individual", 10, 8000, "1 unidad")); }
    @FXML public void agregarTamal() { agregarProducto(new ProductoLechona("Tamal", "Porción individual", 10, 9000, "1 unidad")); }
    @FXML public void agregarCuero3() { agregarProducto(new ProductoLechona("Cuero x3", "Porción de 3 unidades", 10, 3000, "3 unidades")); }
    @FXML public void agregarCuero5() { agregarProducto(new ProductoLechona("Cuero x5", "Porción de 5 unidades", 10, 5000, "5 unidades")); }
    @FXML public void agregarArepa() { agregarProducto(new ProductoLechona("Arepa", "Adición", 10, 400, "1 unidad")); }

    @FXML public void agregarCorriente() { agregarProducto(new ProductoRestaurante("Corriente", "Plato del día", 10, 12000, "Corriente", null)); }
    @FXML public void agregarFrijolada() { agregarProducto(new ProductoRestaurante("Frijolada", "Plato típico", 10, 13000, "Especial", null)); }
    @FXML public void agregarSancocho() { agregarProducto(new ProductoRestaurante("Sancocho", "Sopa tradicional", 10, 18000, "Sopa", null)); }

    @FXML public void agregarBebida15() { agregarProducto(new Producto("Gaseosa 1.5L", "Botella grande", 10, 8000)); }
    @FXML public void agregarBebida1L() { agregarProducto(new Producto("Gaseosa 1L", "Botella mediana", 10, 5500)); }
    @FXML public void agregarBebida500() { agregarProducto(new Producto("Gaseosa 500ml", "Botella pequeña", 10, 4000)); }
    @FXML public void agregarBebida350() { agregarProducto(new Producto("Gaseosa 350ml", "Lata o botella pequeña", 10, 3000)); }
    @FXML public void agregarTe() { agregarProducto(new Producto("Te", "Botella mediana", 10, 4000)); }
    @FXML public void agregarAguaBotella() { agregarProducto(new Producto("Agua Botella", "Agua embotellada", 10, 2800)); }
    @FXML public void agregarAguaGas() { agregarProducto(new Producto("Agua Gas", "Botella mediana", 10, 2800)); }
    @FXML public void agregarChocolate() { agregarProducto(new Producto("Chocolate", "Bebida caliente", 10, 3000)); }
    @FXML public void agregarCafeLeche() { agregarProducto(new Producto("Café con leche", "Bebida caliente", 10, 3000)); }
    @FXML public void agregarTinto() { agregarProducto(new Producto("Tinto", "Café negro", 10, 2500)); }
    @FXML public void agregarPreparada() { agregarProducto(new Producto("Preparada", "Bebida especial", 10, 2000)); }
    @FXML public void agregarAguaVaso() { agregarProducto(new Producto("Agua en vaso", "Agua servida", 10, 1000)); }

    // ==================== MÉTODOS DE LÓGICA ====================
    private void agregarProducto(Producto producto) {
        int cantidad = 1;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText());
            if (cantidad <= 0) cantidad = 1;
        } catch (NumberFormatException e) {
            cantidad = 1;
        }

        Producto copiaProducto = new Producto(producto.getNombre(), producto.getDescripcion(), cantidad, producto.getPrecio());
        listaProductos.add(copiaProducto);

        total += producto.getPrecio() * cantidad;
        lblTotal.setText(String.format("Total: $%,.0f", total));
    }

    @FXML
public void confirmarVenta() {
    if (listaProductos.isEmpty()) {
        mostrarAlerta("No hay productos seleccionados", Alert.AlertType.WARNING);
        return;
    }

    try {
        List<VentaDetalle> detalles = new ArrayList<>();
        for (Producto p : listaProductos) {
            Producto productoBD = productoService.buscarPorNombre(p.getNombre());
            if (productoBD == null) {
                mostrarAlerta("El producto " + p.getNombre() + " no existe en la base de datos. Compra cancelada.", Alert.AlertType.ERROR);
                return;
            }

            VentaDetalle detalle = new VentaDetalle();
            detalle.setProducto(productoBD);
            detalle.setCantidad(p.getStock());
            detalle.setSubtotal(p.getPrecio() * p.getStock());
            detalles.add(detalle);
        }

        Venta venta = new Venta();
        venta.setProductos(detalles);
        venta.setUsuario(usuarioActual);
        venta.setTotal(total);
        venta.setFecha(LocalDateTime.now());

        // Aquí es donde asignas la venta a cada detalle
        for (VentaDetalle detalle : detalles) {
            detalle.setVenta(venta);
        }

        ventaService.confirmarVenta(venta);

        listaProductos.clear();
        total = 0;
        lblTotal.setText("Total: $0");

        mostrarAlerta("Venta registrada con éxito", Alert.AlertType.INFORMATION);

    } catch (Exception e) {
        e.printStackTrace();
        mostrarAlerta("Error al registrar la venta: " + e.getMessage(), Alert.AlertType.ERROR);
    }
}


    private void mostrarAlerta(String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle("Sistema de Ventas");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
