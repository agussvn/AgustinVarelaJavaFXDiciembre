package edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers;

import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.NavigationManager;
import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainLayoutController {

    private NavigationManager navigationManager;

    @FXML
    private Button btnCerrarSesion;

    @FXML
    public void initialize(){
        if(btnCerrarSesion != null){
            btnCerrarSesion.setDisable(true);
        }
    }

    @Override
    public void setNavigationManager(NavigationManager manager){
        this.navigationManager=manager;
    }
    public void setSesionIniciada(boolean iniciada){
        if(btnCerrarSesion != null){
            btnCerrarSesion.setDisable(!iniciada);
        }
    }
    @FXML
    private void cerrarSesion(){
        navigationManager.navegarA(ViewType.LOGIN);
    }

}
