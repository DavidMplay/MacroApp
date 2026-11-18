module com.david {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.david to javafx.fxml;
    exports com.david;
}
