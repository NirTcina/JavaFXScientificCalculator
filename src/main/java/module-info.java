module com.tsuneyo.scical {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.tsuneyo.scical;
    opens com.tsuneyo.scical.controller to javafx.fxml;
}
