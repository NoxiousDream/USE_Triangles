module com.example.triangles_use {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.triangles_use to javafx.fxml;
    exports com.example.triangles_use;
}