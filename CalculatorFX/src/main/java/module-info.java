module com.barkova.calculatorfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.barkova.calculatorfx to javafx.fxml;
    exports com.barkova.calculatorfx;


    exports com.barkova.calculatorfx.controllers to javafx.fxml;
    opens com.barkova.calculatorfx.controllers to javafx.fxml;
}