module ec.edu.espoch.logaritmodiferencial {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.logaritmodiferencial.controller to javafx.fxml;
    exports ec.edu.espoch.logaritmodiferencial;
}
