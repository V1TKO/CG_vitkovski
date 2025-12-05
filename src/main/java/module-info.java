module com.example.vitchess {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.vitchess to javafx.fxml;
    exports com.example.vitchess;
}