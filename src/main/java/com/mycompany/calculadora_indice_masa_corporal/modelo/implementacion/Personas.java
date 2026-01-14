
package com.mycompany.calculadora_indice_masa_corporal.modelo.implementacion;

import com.mycompany.calculadora_indice_masa_corporal.modelo.objetos.Persona;
import com.mycompany.calculadora_indice_masa_corporal.modelo.interfaces.IPersonas;


public class Personas implements IPersonas{
        @Override
public String calcularImc(Persona persona) {
    double imc = calcular(persona.getAltura(), persona.getPeso());

    if (imc < 18.5) {
        return "Bajo peso";
    } else if (imc < 25) {
        return "Normal";
    } else if (imc < 30) {
        return "Sobrepeso";
    } else {
        return "Obesidad";
    }

        }
        private double calcular(double altura, double peso){
            return peso/(altura * altura);
        }
}
