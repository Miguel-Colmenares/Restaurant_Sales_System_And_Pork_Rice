package com.system.demo.controller;

import com.system.demo.model.Usuario;
import com.system.demo.service.UsuarioService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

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
            // Aquí podrías abrir otra escena (ej. Panel principal)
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