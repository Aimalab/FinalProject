module ipap.finalproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens ipap.finalproject to javafx.fxml;
    exports ipap.finalproject;
}