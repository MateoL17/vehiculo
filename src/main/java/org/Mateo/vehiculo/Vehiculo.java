package org.Mateo.vehiculo;
/*
 * Author: Mateo Lasso
 * Fecha: 25-10-2025
 * Versión: 1.0
 * Descripción: Esta clase denominada Vehiculo es la clase padre donde se heredara diferentes variables y metodos abstractos.
 *
 * Nota: clase abstracta es una clase que no puede ser instanciada directamentes es decir no se pueden crear objetos a partir de ella.
 * Su principal propósito es servir como modelo o plantilla para que otras clases hereden sus caracteristicas.
 * Las clases abstractas se utilizan cuando se quiere definir un comportamiento común para un conjunto de clases relacionadas, pero dejando
 * ciertos detalles sin implementar, para que las subclases los definan según sus propias necesidades.
 * */

public abstract class Vehiculo {
    int velocidadActual;
    int velocidadMaxima;

    /*
     * Metodo constructor
     * @param velocidadActual Parámetro que define la velocidad actual del vehículo
     * @param velocidadMaxima Parámetro que defina la velocidad maxima del vehículo
     * */

    public Vehiculo(int velocidadActual, int velocidadMaxima) {
        this.velocidadActual = velocidadActual;
        this.velocidadMaxima = velocidadMaxima;
    }

    /*
     * Metodo void para imprimir
     * */

    public void imprimir() {
        System.out.println("Velocidad Actual: " + velocidadActual);
        System.out.println("Velocidad Maxima: " + velocidadMaxima);
    }

    /*
     * Metodo abstracto que permite incrementar la velocidad de un vehículo
     * @param acelerar Parámetro que define el incremento de la velocidad de un vehículo
     *
     * Nota: Un metodo abstracto es aquel que se declara pero no se implementa dentro de una clase abstracta.
     * Su cuerpo es remplazado por una declaración vacia, y las clases hijas (subclases) son las responsables
     * de proporcionar la implementación concreta del metodo
     * */

    abstract void acelerar(int velocidad);

    /*
     * Metodo abstracto que permite desincrementar la velocidad de un vehículo
     * @param frena Parámetro que define el decremento de la velocidad de un vehículo
     * */

    abstract void frenar(int velocidad);
}
