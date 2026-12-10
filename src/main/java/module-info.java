module cl.duoc.examen_final_verona_1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;
    requires mysql.connector.j;

    opens cl.duoc.examen_final_verona_1 to javafx.fxml;
    opens cl.duoc.examen_final_verona_1.Controller to javafx.fxml;
    exports cl.duoc.examen_final_verona_1;
}