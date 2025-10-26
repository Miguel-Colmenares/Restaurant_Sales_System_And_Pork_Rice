package com.system.demo.controller;

import com.system.demo.model.Usuario;
import com.system.demo.service.UsuarioService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

    // 👇 Se inyecta el contexto de Spring para poder cargar el siguiente FXML
    @Autowired
    private ApplicationContext springContext;

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    public void handleLogin(ActionEvent event) {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        Usuario usuario = usuarioService.login(username, password);

        if (usuario != null && usuario.isActivo()) {
            mostrarAlerta("Bienvenido, " + usuario.getUsername(), Alert.AlertType.INFORMATION);

            // === Abrir la vista del menú ===
            try {
                // 👇 Ajusta la ruta si tu FXML está dentro de una subcarpeta (por ejemplo: /view/Menu.fxml)
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/Menu.fxml"));
                loader.setControllerFactory(springContext::getBean); // ✅ importante para usar Spring
                Parent root = loader.load();

                Stage stage = new Stage();
                stage.setTitle("Menú Principal");
                stage.setScene(new Scene(root));
                stage.show();

                // Cerrar la ventana actual (login)
                Stage currentStage = (Stage) txtUsername.getScene().getWindow();
                currentStage.close();

            } catch (IOException e) {
                e.printStackTrace();
                mostrarAlerta("Error al cargar el menú", Alert.AlertType.ERROR);
            }

        } else {
            mostrarAlerta("Usuario o contraseña incorrectos", Alert.AlertType.ERROR);
        }
    }

    private void mostrarAlerta(String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle("Inicio de Sesión");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
