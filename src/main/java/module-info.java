module com.manus.javafx.activities {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.java.javafx.activities to javafx.fxml;
    exports com.java.javafx.activities;
}
