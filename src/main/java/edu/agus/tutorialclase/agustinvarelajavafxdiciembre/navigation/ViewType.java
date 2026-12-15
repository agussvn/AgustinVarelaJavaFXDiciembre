package edu.agus.tutorialclase.agustinvarelajavafxdiciembre.navigation;

public enum ViewType {
    BIENVENIDA("bienvenida-view.fxml","Bienvenida"),
    LOGIN("login-view.fxml","Login");

    private static final String Path = "/edu/agus/tutorialclase/agustinvarelajavafxdiciembre/";
    private final String archFXML;
    private final String titulo;

    ViewType(String archFXML,String titulo){
        this.archFXML=archFXML;
        this.titulo=titulo;
    }

    public String getTitulo(){
        return titulo;
    }
    public String getRutaFXML(){
        return Path + archFXML;
    }
}
