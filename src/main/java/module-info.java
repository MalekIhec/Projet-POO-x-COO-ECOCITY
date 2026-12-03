module com.ihec.l2bi1.greenblock.greenblock {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.ikonli.javafx;

    opens com.ihec.l2bi1.greenblock.greenblock to javafx.fxml;
    exports com.ihec.l2bi1.greenblock.greenblock;
}