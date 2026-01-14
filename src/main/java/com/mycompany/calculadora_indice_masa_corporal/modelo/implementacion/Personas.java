
package com.mycompany.calculadora_indice_masa_corporal.modelo.implementacion;

import com.mycompany.calculadora_indice_masa_corporal.modelo.objetos.Persona;
import com.mycompany.calculadora_indice_masa_corporal.modelo.interfaces.IPersonas;


public class Personas implements IPersonas{
        @Override
        public String calcularImc(Persona persona){
            String respuesta = "";
            double valor = calcular (persona.getAltura(),persona.getPeso());
            
            if(valor < 16.5){
                respuesta = "delgado";
            }
            else if (valor >= 16.5 || valor <= 24){
                respuesta = "normal";
            }
            else  {
                respuesta = "sobrepeso";
            }
            return respuesta;
        }
        private double calcular(double altura, double peso){
            return peso/(altura * altura);
        }
}
