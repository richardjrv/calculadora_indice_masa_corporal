
package com.mycompany.calculadora_indice_masa_corporal.controller.usecase;

import com.mycompany.calculadora_indice_masa_corporal.modelo.implementacion.Personas;
import com.mycompany.calculadora_indice_masa_corporal.modelo.interfaces.IPersonas;

public class ControladorPersona {
    
    private IPersonas personas;
    // constructor

    public ControladorPersona() {
        
        this.personas =  new Personas();
    }
    
}
