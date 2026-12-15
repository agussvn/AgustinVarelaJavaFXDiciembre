package edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers;

import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.NavigationManager;
import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;

public class MainLayoutController {

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager){
        this.navigationManager=manager;
    }
    @FXML
    private void irABienvenida(){
        navigationManager.navegarA(ViewType.BIENVENIDA);
    }
    @FXML
    private void irALogin(){
        navigationManager.navegarA(ViewType.LOGIN);
    }
}
