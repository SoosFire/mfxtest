module app.haarmonika {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.ikonli.javafx;
    requires atlantafx.base;
    requires VirtualizedFX;
    requires MaterialFX;

    opens app.haarmonika to javafx.fxml;
    exports app.haarmonika;
}