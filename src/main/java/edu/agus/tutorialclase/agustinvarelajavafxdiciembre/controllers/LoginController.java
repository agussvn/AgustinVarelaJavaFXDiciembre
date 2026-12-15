package edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers;

import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.NavigationManager;
import edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation.ViewType;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    private NavigationManager navigationManager;

    @FXML
    private PasswordField pssField;
    @FXML
    private TextField txtUsuario;


    public void setNavigationManager(NavigationManager manager){
        this.navigationManager=manager;
    }
    @FXML
    private void cerrarSesion(){
        navigationManager.navegarA(ViewType.BIENVENIDA);
    }
    @FXML
    private void onIrBienvenido(){
        navigationManager.navegarA(ViewType.BIENVENIDA);
    }



}
