package ec.edu.espoch.logaritmodiferencial.controller;

import ec.edu.espoch.logaritmodiferencial.dao.ProblemaDaoImplemet;
import ec.edu.espoch.logaritmodiferencial.model.DiferenciacionLog;
import ec.edu.espoch.logaritmodiferencial.model.OperacionMath;
import ec.edu.espoch.logaritmodiferencial.model.Problema;
import ec.edu.espoch.logaritmodiferencial.util.CalculadoraLog;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PrimaryController {

    @FXML
    private TextField txtFuncion;

    @FXML
    private TextArea txtResultado;

    @FXML

private void resolver() {

    String funcion = txtFuncion.getText();

    if (!CalculadoraLog.validar(funcion)) {
        txtResultado.setText("Ingrese una función válida.");
        return;
    }

    Problema problema = new Problema();
    problema.setFuncion(funcion);

    OperacionMath operacion = new DiferenciacionLog();

    problema = operacion.resolver(problema);

    txtResultado.setText(problema.getResultado());

    ProblemaDaoImplemet dao = new ProblemaDaoImplemet();
    dao.guardar(problema);
}
    @FXML
    private void abrirVentanaLimpiar() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/ec/edu/espoch/logaritmodiferencial/secondary.fxml")
            );

            Parent root = loader.load();

            SecondaryController controller
                    = loader.getController();

            controller.setPrimaryController(this);

            Stage stage = new Stage();

            stage.setTitle("Autenticación");

            stage.initModality(
                    Modality.APPLICATION_MODAL
            );

            stage.setScene(
                    new Scene(root)
            );

            stage.setResizable(false);

            stage.showAndWait();

        } catch (IOException e) {

            txtResultado.setText(
                    "Error al abrir la ventana de autenticación."
            );
        }
    }

    public void limpiarCampos() {

        txtFuncion.clear();
        txtResultado.clear();

    }
}
