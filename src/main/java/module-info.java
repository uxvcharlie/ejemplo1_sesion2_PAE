module com.example.ejemplo1_s2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ejemplo1_s2 to javafx.fxml;
    exports com.example.ejemplo1_s2;
}