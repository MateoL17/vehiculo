package org.Mateo.vehiculo;
/*
 * Author: Mateo Lasso
 * Fecha y Version: 25-10-2025 Version: 1.0
 * Descripción: En esta clase denominada Terrestre se calcula la velocidad de un vehiculo terrestre
 * para saber si supera la velocidad maxima permitida, y tambien está el metodo para calcular las
 * revoluciones de un motor.
 * */

public class Terrestre extends Vehiculo implements Motor {
    private int cantidadLlantas;
    private String uso;

    /*
     * Constructor de la clase Terrestre
     * @param velocidadActual Parámetro que define la velocidad actual de un vehiculo terrestre
     * @param velocidadMaxima Parámetro que define la velocidad máxima permitida para un
     * vehículo terrestre.
     * @param uso Parámetro que define si esta en uso el vehículo o no.
     * */

    public Terrestre(int velocidadActual, int velocidadMaxima, int cantidadLlantas, String uso) {
        // Invoca al constructor de la clase padre
        super(velocidadActual, velocidadMaxima);
        this.cantidadLlantas = cantidadLlantas;
        this.uso = uso;
    }

    /*
     * Implementación del metodo abstracto acelerar heredado de un vehículo que permite incrementar
     * la velocidad de un vehículo terrestre
     * @param velocidad Parámetro que define el incremento de la velocidad de un vehiculo terrestre
     * */

    public void acelerar(int velocidad) {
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
     * @param velocidad Parámetro que define el decremento de la velocidad de un vehiculo terrestre
     * */

    public void frenar(int velocidad) {
        int vel = velocidadActual - velocidad;
        if (vel < 0) {
            System.out.println("La velocidad no puede ser negativa");
        } else {
            velocidadActual = vel;
            System.out.println("Frenando. Nueva velocidad: " + velocidadActual);
        }
    }

    /*
     * Implementación del metodo abstracto calcularRevolucionesMotor heredado de Vehiculo que calcula
     * las revoluciones de un motor como la multiplicación de su fuerza por su radio
     * @param fuerza Parámetro que define la fuerza del motor de un vehículo
     * @param radio Parámetro que define el radio del motor de un vehiculo
     * */

    public int calcularRevolucionMotor(int fuerza, int radio) {
        return (fuerza * radio);
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Cantidad de llantas: " + cantidadLlantas);
        System.out.println("Uso: " + uso);
    }
}
