module sistem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports sistem;
    opens sistem to javafx.fxml;
}