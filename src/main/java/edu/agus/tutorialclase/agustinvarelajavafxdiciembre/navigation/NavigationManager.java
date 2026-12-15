package edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation;

import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers.BienvenidoController;
import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers.MainLayoutController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.net.URL;

public class NavigationManager {

    private final BorderPane layoutPrincipal;
    private final MainLayoutController mainLayoutController;

    public NavigationManager(BorderPane layoutPrincipal, MainLayoutController mainLayoutController){
        if(layoutPrincipal==null){
            throw new IllegalArgumentException("El layout no puede ser nulo");
        }
        this.layoutPrincipal=layoutPrincipal;
        this.mainLayoutController=mainLayoutController;
    }

    public void navegarA(ViewType destino) {
        navegarA(destino, null);
    }

    public void navegarA(ViewType destino, String nombreUsuario) {
        try {
            URL urlFxml = getClass().getResource(destino.getRutaFXML());
            if (urlFxml == null) {
                throw new IllegalArgumentException("No se encontró el archivo FXML: " + destino.getRutaFXML());
            }

            FXMLLoader fxmlLoader = new FXMLLoader(urlFxml);
            Parent vista = fxmlLoader.load();

            Object controller = fxmlLoader.getController();
            if (controller instanceof NavigationAware nav) {
                nav.setNavigationManager(this);
            }
            if (controller instanceof BienvenidoController bienvenidoCtrl && nombreUsuario != null) {
                bienvenidoCtrl.setNombreUsuario(nombreUsuario);
            }

            layoutPrincipal.setCenter(vista);

            if (mainLayoutController != null) {
                mainLayoutController.setSesionIniciada(destino == ViewType.BIENVENIDA);
            }

        } catch (IOException e) {
            throw new RuntimeException("Error cargando FXML: " + destino.getRutaFXML(), e);
        }
    }
}

