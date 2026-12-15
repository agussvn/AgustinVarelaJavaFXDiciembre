package edu.agus.tutorialclase.agustinvarelajavafxdiciembre;

import com.sun.tools.javac.Main;
import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers.MainLayoutController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("main-layout.fxml"));
        BorderPane vista = fxmlLoader.load();

        MainLayoutController mlc = fxmlLoader.getController();

    }
}
