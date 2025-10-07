package com.system.demo;  // ESTE ES EL PACKAGE PRINCIPAL

import com.system.demo.model.Usuario;
import com.system.demo.model.Rol;
import com.system.demo.service.UsuarioService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class JavaFXApplication extends Application {

    private ConfigurableApplicationContext context;

    @Override
    public void init() {
        context = SpringApplication.run(JavaFXApplication.class);

        // Crear un usuario por defecto al iniciar
        UsuarioService usuarioService = context.getBean(UsuarioService.class);

    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Login.fxml"));
        loader.setControllerFactory(context::getBean);
        Parent root = loader.load();

        stage.setScene(new Scene(root));
        stage.setTitle("Sistema Lechonería");
        stage.show();
    }

    @Override
    public void stop() {
        context.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
