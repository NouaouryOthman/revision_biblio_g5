module emsi.biblio {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens emsi.biblio.ui to javafx.fxml;
    exports emsi.biblio.ui;
}
