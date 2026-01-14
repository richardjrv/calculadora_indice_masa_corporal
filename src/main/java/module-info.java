module com.mycompany.calculadora_indice_masa_corporal {
    requires javafx.controls;
    requires javafx.fxml;
    
    opens com.mycompany.calculadora_indice_masa_corporal.controller.interfaces to javafx.fxml;
    //opens com.mycompany.calculadora_indice_masa_corporal to javafx.fxml;
    exports com.mycompany.calculadora_indice_masa_corporal;
}
