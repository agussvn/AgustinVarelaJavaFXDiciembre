package edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.net.URL;

public class NavigationManager {

    private final BorderPane layoutPrincipal;

    public NavigationManager(BorderPane layoutPrincipal){
        if(layoutPrincipal==null){
            throw new IllegalArgumentException("El layoutPrincipal(BorderPane) no puede ser nulo.");
        }
        this.layoutPrincipal=layoutPrincipal;
    }

    public void navegarA(ViewType destino){
        try{
            URL urlFxml = getClass().getResource(destino.getRutaFXML());
            if(urlFxml==null){
                throw new IllegalArgumentException("La ruta del fxml es nula");
            }

            FXMLLoader fxmlLoader = new FXMLLoader(urlFxml);
            Parent vista = fxmlLoader.load();

            Object controller = fxmlLoader.getController();
            if(controller instanceof NavigationAware nav){
                nav.setNavigationManager(this);
            }
            layoutPrincipal.setCenter(vista);

            //FALTA HACER lookup priority//
        } catch (IOException e){
            throw new RuntimeException("Error");
        }
    }
}
