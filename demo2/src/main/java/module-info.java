module com.example.demo2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires de.jensd.fx.glyphs.fontawesome;
    requires java.sql;
    requires mysql.connector.java;
    requires jbcrypt;




    opens com.example.demo2 to javafx.fxml;
    exports com.example.demo2;
}