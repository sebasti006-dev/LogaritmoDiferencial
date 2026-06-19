package ec.edu.espoch.logaritmodiferencial.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;

public class SecondaryController {

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMensaje;

    private final String PASSWORD = "admin123";

    private PrimaryController primaryController;

    public void setPrimaryController(
            PrimaryController primaryController) {

        this.primaryController = primaryController;

    }

    @FXML
    private void validarPassword() {

        String password
                = txtPassword.getText();

        if (password.equals(PASSWORD)) {

            primaryController.limpiarCampos();

            Stage stage
                    = (Stage) txtPassword
                            .getScene()
                            .getWindow();

            stage.close();

        } else {

            lblMensaje.setText(
                    "Contraseña incorrecta"
            );

            txtPassword.clear();

            txtPassword.requestFocus();

        }
    }

    @FXML
    private void cancelar() {

        Stage stage
                = (Stage) txtPassword
                        .getScene()
                        .getWindow();

        stage.close();

    }
}
