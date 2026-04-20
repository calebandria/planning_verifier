module com.caleb.desktop.planning_verifier {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires static lombok;
    requires org.apache.poi.poi;

    opens com.caleb.desktop.planning_verifier to javafx.fxml;
    exports com.caleb.desktop.planning_verifier;
}