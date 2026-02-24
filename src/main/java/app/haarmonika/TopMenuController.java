package app.haarmonika;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.IOException;

public class TopMenuController {

    @FXML
    private void goHome(ActionEvent event) throws IOException {
        SceneNavigator.switchTo(event, "Main.fxml");
    }

    @FXML
    private void goEarnings(ActionEvent event) throws IOException {
        SceneNavigator.switchTo(event, "Home.fxml");
    }

    @FXML
    private void goSettings(ActionEvent event) throws IOException {
        SceneNavigator.switchTo(event, "Settings.fxml");
    }
}
