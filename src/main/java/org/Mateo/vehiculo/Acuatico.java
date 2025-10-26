package org.Mateo.vehiculo;
/*
 * Author: Mateo Lasso
 * Fecha: 25-10-2025
 * Version: 1.0
 * Descripción: En esta clase denominada Acuatico se define la velocidad y el vehículo acuático
 * */

public class Acuatico extends Vehiculo implements Motor, Vela {
    private String tipo;
    private int capacidadPasajeros;

    /*
     * Constructor de la clase Acuatico
     * @param velocidadActual Parámetro que define la velocidad actual de un vehículo acuatico
     * @param velocidadMaxima Parámetro que define la velocidad máxima permitida para un vehículo acuatico.
     * @param tipo Parámetro que define el tipo de vehículo.
     * @param capacidadPasajeros Parámetro que define la cantidad de pasajeros que se encuentran en el vehículo.
     * */

    public Acuatico(int velocidadActual, int velocidadMaxima, String tipo, int capacidadPasajeros) {
        // Invocamos al constructor de la clase padre
        super(velocidadActual, velocidadMaxima);
        this.tipo = tipo;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    /*
     * Implementación del metodo abstracto acelerar heredado de Vehiculo que permite incrementar la velocidad
     * del vehículo acuatico.
     * @param velocidad Parámetro que define el incremento de velocidad de un vehículo acuatico.
     * */

    void acelerar(int velocidad) {
        int vel = velocidadActual + velocidad;
        if (vel > velocidadMaxima) {
            System.out.println("Supera la velocidad maxima permitida");
        } else {
            velocidadActual = vel;
            System.out.println("Acelerando. Nueva velocidad: " + velocidadActual);
        }
    }

    /*
     * Implementación del metodo abstracto frenar heredado de Vehiculo
     * @param velocidad Parámetro que define el decremento de velocidad de un vehículo acuatico.
     * */

    void frenar(int velocidad) {
        int vel = velocidadActual - velocidad;
        if (vel < 0) {
            System.out.println("La velocidad no puede ser negativa");
        } else {
            velocidadActual = vel;
            System.out.println("Frenando. Nueva velocidad: " + velocidadActual);
        }
    }

    /*
     * Implementación del metodo abstracto calcularRevolucionesMotor heredado de Vehiculo que calcula las revoluciones
     * de un motor como la multiplicación de su fuerza por su radio.
     * @param fuerza Parámetro que define la fuerza que tiene el motor de un vehículo acuático.
     * @param radio Parámetro que define el radio de un motor de un vehículo acuático.
     * */

    public int calcularRevolucionMotor(int fuerza, int radio) {
        return (fuerza * radio);
    }

    /*
     * Implementación de un metodo abstracto recomendarVelocidad proveniente de la interfaz Vela que recomienda una determinada velocidad
     * del vehículo de acuerdo a la velocidad del viento.
     * @param velocidadViento Parámetro que define la velocidad del viento que influenciará la velocidad actual del vehículo.
     * */

    public void recomendarVelocidad(int velocidadViento) {
        if (velocidadViento > 80 || velocidadViento < 10) {
            System.out.println("Velocidad del viento: " + velocidadViento + " km/h - No es recomendable navegar");
            velocidadActual = 0;
        } else {
            System.out.println("Velocidad del viento: " + velocidadViento + " km/h - Condiciones favorables para navegar");
        }
    }

    /*
    * Metodo para imprimir los resultados.
    * */

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Tipo: " + tipo);
        System.out.println("Capacidad de pasajeros: " + capacidadPasajeros);
    }
}
