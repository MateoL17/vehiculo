package org.Mateo.vehiculo;
/*
* Author: Mateo Lasso
* Fecha: 25-10-2025
* Version: 1.0
* Descripción: Esta interfaz denominada Vela modela una superficie utilizada para propulsar una embarcación mediante la
* acción del viento sobre ella. La interfaz sera implementada por la clase Acuatico
* */

public interface Vela {
    /*
    * Metodo abstracto que recomienda una determinada velocidad del vehiculo de acuerdo a la velocidad del viento
    * @param velocidadViento Parámetro que define la velocidad del viento que influenciará
    * en la velocidad actual del vehículo.
    * */

    void recomendarVelocidad(int velocidadViento);
}
