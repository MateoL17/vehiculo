package org.Mateo.vehiculo;
/*
* Author: Mateo Lasso
* Fecha y Version: 25-10-2025 Version: 1.0
* Descripción: Esta interfaz denominada Motor modela un motor que sera implementado por las clases Terrestre y Acuatico
* */

public interface Motor {

    /*
    * Metodo abstracto que permite calcular las revoluciones de un motor a partir de la fuerza y radio del motor
    * @param fuerza Parámetro que define la fuerza del motor de un vehículo
    * @param radio Parámetro que define el radio del motor de un vehículo
    * */

    int calcularRevolucionMotor(int fuerza, int radio);
}
