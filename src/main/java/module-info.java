module com.example.labpracticecalc {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.labpracticecalc to javafx.fxml;
    exports com.example.labpracticecalc;
}