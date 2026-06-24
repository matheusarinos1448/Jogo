module com.mycompany.tfi {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.postgresql.jdbc;
    
    opens controller to javafx.fxml;

    exports com.mycompany.tfi;
}