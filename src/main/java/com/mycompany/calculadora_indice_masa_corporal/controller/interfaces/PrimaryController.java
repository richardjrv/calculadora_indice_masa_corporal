package com.mycompany.calculadora_indice_masa_corporal.controller.interfaces;

import com.mycompany.calculadora_indice_masa_corporal.controller.usecase.ControladorPersona;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PrimaryController {
   // atributos
    private ControladorPersona controladorPersona;
    @FXML
    private TextField txtAltura;

    @FXML
    private TextField txtPeso;

    @FXML
    private Label lbRespuesta;

    public PrimaryController(){
        this.controladorPersona = new ControladorPersona(this);
    }
    // metodos
    
    @FXML
    private void switchToSecondary() throws IOException {
       // App.setRoot("secondary");
    }
    @FXML
    private void capturaDatos() throws IOException {
       // App.setRoot("secondary");
       String peso=txtPeso.getText();
       String altura=txtAltura.getText();
       controladorPersona.controladorDatos(peso,altura);           
    }
    /*public void mostarError () throws IOException {
        lbRespuesta.setText(capturaError);
    }
    */
    public String capturarError (String mensaje)  {
        System.out.println(mensaje);
        lbRespuesta.setText(mensaje);
        return mensaje;
    }
     public void mostrarResultado (String mensaje)  {
         lbRespuesta.setText(mensaje);
     }
}
