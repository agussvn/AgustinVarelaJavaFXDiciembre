package edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers;

import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.NavigationManager;
import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;

public class MainLayoutController {

    private NavigationManager navigationManager;

    public void setNavigationManager(NavigationManager manager){
        this.navigationManager=manager;
    }
    @FXML
    private void cerrarSesion(){
        navigationManager.navegarA(ViewType.BIENVENIDA);
    }

}
