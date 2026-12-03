module com.lubiasystem.medeord {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.lubiasystem.medeord to javafx.fxml;
    exports com.lubiasystem.medeord;
    exports com.lubiasystem.medeord.clases;
    exports com.lubiasystem.medeord.controller;
    opens com.lubiasystem.medeord.controller to javafx.fxml;
}