module edu.agus.tutorialclase.agustinvarelajavafxdiciembre {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.agus.tutorialclase.agustinvarelajavafxdiciembre to javafx.fxml;
    exports edu.agus.tutorialclase.agustinvarelajavafxdiciembre;
}