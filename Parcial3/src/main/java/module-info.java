module com.example.parcial3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;
    requires com.example.parcial3;


    opens com.example.parcial3 to javafx.fxml;
    exports com.example.parcial3;
}