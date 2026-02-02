module com.workshop.carworkshopmanagement {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.workshop.carworkshopmanagement to javafx.fxml;
    exports com.workshop.carworkshopmanagement;
}