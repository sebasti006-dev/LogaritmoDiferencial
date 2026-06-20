package ec.edu.espoch.logaritmodiferencial.controller;

import ec.edu.espoch.logaritmodiferencial.dao.ProblemaDaoImplemet;
import ec.edu.espoch.logaritmodiferencial.model.DiferenciacionLog;
import ec.edu.espoch.logaritmodiferencial.model.OperacionMath;
import ec.edu.espoch.logaritmodiferencial.model.Problema;
import ec.edu.espoch.logaritmodiferencial.util.CalculadoraLog;

import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PrimaryController {

    @FXML
    private ComboBox<String> cbTipoLogaritmo;

    @FXML
    private TextField txtBase;

    @FXML
    private TextField txtFuncion;

    @FXML
    private TextArea txtResultado;

    @FXML
    public void initialize() {

        cbTipoLogaritmo.setItems(
                FXCollections.observableArrayList(
                        "Logaritmo Natural (ln)",
                        "Logaritmo Base a (log)"
                )
        );

        txtBase.setDisable(true);

        txtBase.setPromptText("No se necesita base");

        txtFuncion.setPromptText(
                "Seleccione un tipo de logaritmo"
        );

        cbTipoLogaritmo.setOnAction(
                e -> cambiarTipo()
        );
    }

    private void cambiarTipo() {

        String tipo =
                cbTipoLogaritmo.getValue();

        txtBase.clear();
        txtFuncion.clear();
        txtResultado.clear();

        if ("Logaritmo Natural (ln)"
                .equals(tipo)) {

            txtBase.setDisable(true);

            txtBase.setPromptText(
                    "No se necesita base"
            );

            txtFuncion.setPromptText(
                    "Ejemplo: x^3+1"
            );
        }

        if ("Logaritmo Base a (log)"
                .equals(tipo)) {

            txtBase.setDisable(false);

            txtBase.setPromptText(
                    "Ejemplo: 2"
            );

            txtFuncion.setPromptText(
                    "Ejemplo: x^3+5x"
            );
        }
    }

    @FXML
    private void resolver() {

        String tipo =cbTipoLogaritmo.getValue();

        if (tipo == null) {txtResultado.setText("Seleccione un tipo de logaritmo."   );

            return;
        }

        String u =txtFuncion.getText();

        if (!CalculadoraLog.validar(u)) {
            txtResultado.setText("Ingrese u(x).");

            return;
        }

        String funcion;

        if ("Logaritmo Natural (ln)"
                .equals(tipo)) {

            funcion =  "ln(" + u + ")";

        } else {

            String base =txtBase.getText();

            if (!CalculadoraLog.validar(base)) {

                txtResultado.setText("Ingrese la base del logaritmo."  );

                return;
            }

            funcion = "log_" + base+ "(" + u + ")";
        }

        Problema problema =new Problema();

        problema.setFuncion(funcion);

        OperacionMath operacion = new DiferenciacionLog();

        problema =operacion.resolver(problema);

        txtResultado.setText(problema.getResultado());

        ProblemaDaoImplemet dao = new ProblemaDaoImplemet();

        dao.guardar(problema);
    }

    @FXML
    private void abrirVentanaLimpiar() {

        try {

            FXMLLoader loader =
                    new FXMLLoader(
                            getClass().getResource( "/ec/edu/espoch/logaritmodiferencial/secondary.fxml" )
                    );

            Parent root =loader.load();

            SecondaryController controller = loader.getController();

            controller.setPrimaryController(this);

            Stage stage =new Stage();

            stage.setTitle("Autenticación" );

            stage.initModality(  Modality.APPLICATION_MODAL);

            stage.setScene(  new Scene(root));

            stage.setResizable(false);

            stage.showAndWait();

        } catch (IOException e) {

            txtResultado.setText(
                    "Error al abrir la ventana."
            );
        }
    }

    public void limpiarCampos() {

        txtFuncion.clear();
        txtBase.clear();
        txtResultado.clear();

        cambiarTipo();
    }
}