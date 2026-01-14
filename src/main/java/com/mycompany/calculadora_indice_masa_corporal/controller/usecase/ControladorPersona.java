
package com.mycompany.calculadora_indice_masa_corporal.controller.usecase;
//
import com.mycompany.calculadora_indice_masa_corporal.controller.interfaces.PrimaryController;
import com.mycompany.calculadora_indice_masa_corporal.modelo.implementacion.Personas;
import com.mycompany.calculadora_indice_masa_corporal.modelo.interfaces.IPersonas;
import com.mycompany.calculadora_indice_masa_corporal.modelo.objetos.Persona;

public class ControladorPersona {
    // atributos 
    private IPersonas personas;
    private  PrimaryController primaryController;
    
    // constructor

    public ControladorPersona(PrimaryController primaryController) {   
        this.personas =  new Personas();
        this.primaryController =  primaryController;
    }
    public void controladorDatos(String peso, String altura){
        
        try {
            double alt = Double.parseDouble(altura);
            double pso = Double.parseDouble(peso);
            Persona persona = new Persona ();
            persona.setAltura(alt);
            persona.setPeso(pso);
            String valor = personas.calcularImc( persona);
            primaryController.mostrarResultado(valor);
        } catch (Exception e) {
            // 
        primaryController.capturarError("error"+e);
        }
   
    }
}
