package edu.agus.tutorialclase.agustinvarelajavafxdiciembre;

import com.sun.tools.javac.Main;
import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers.MainLayoutController;
import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.NavigationManager;
import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.ViewType;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("main-layout.fxml"));
        BorderPane vista = fxmlLoader.load();

        MainLayoutController mlc = fxmlLoader.getController();
        NavigationManager nm = new NavigationManager(vista,mlc);
        mlc.setNavigationManager(nm);

        nm.navegarA(ViewType.LOGIN);

        Scene scene = new Scene(vista,480,340);
        stage.setScene(scene);
        stage.setTitle("Menú de Inicio de Sesión");
        stage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}
