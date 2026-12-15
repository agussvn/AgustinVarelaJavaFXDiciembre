package edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers;

import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.NavigationManager;

import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class BienvenidoController {

    private NavigationManager navigationManager;

    @FXML
    private Label lblBienvenida;


    public void setNavigationManager(NavigationManager manager){
        this.navigationManager=manager;
    }
    public void setNombreUsuario(String nombreUsuario) {
        lblBienvenida.setText("Bienvenido, " + nombreUsuario);
    }


}
