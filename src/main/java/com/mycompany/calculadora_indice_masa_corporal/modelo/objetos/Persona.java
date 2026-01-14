
package com.mycompany.calculadora_indice_masa_corporal.modelo.objetos;

public class Persona {
    // atributos
    private double peso;
    private double altura;
    // set and get
    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public String toString() {
        return "Persona{" + "peso=" + peso + ", altura=" + altura + '}';
    }
    
}
