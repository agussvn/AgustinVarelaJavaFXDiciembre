module edu.agus.tutorialclase.agustinvarelajavafxdiciembre {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;


    opens edu.agus.tutorialclase.agustinvarelajavafxdiciembre to javafx.fxml;
    opens edu.agus.tutorialclase.agustinvarelajavafxdiciembre.controllers to javafx.fxml;
    exports edu.agus.tutorialclase.agustinvarelajavafxdiciembre;
}