module app.haarmonika {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.ikonli.javafx;
    requires atlantafx.base;
    requires VirtualizedFX;
    requires MaterialFX;
    requires javafx.base;
    requires org.kordamp.ikonli.core;

    opens app.haarmonika to javafx.fxml;
    exports app.haarmonika;
}