package org.Mateo.vehiculo;
import java.util.Scanner;
/*
 * Author: Mateo Lasso
 * Fecha: 25-10-2025
 * Version: 1.0
 * Descripción: En esta clase denominada Main se ejecutara el programa completo.
 * */

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("====== SISTEMA DE VEHÍCULOS ======");

        // Menu para crear camioneta terrestre
        System.out.println("\n--- CREAR CAMIONETA TERRESTRE ---");
        System.out.print("Velocidad actual: ");
        int velActualTerrestre = scanner.nextInt();
        System.out.print("Velocidad máxima: ");
        int velMaxTerrestre = scanner.nextInt();
        System.out.print("Cantidad de llantas: ");
        int llantas = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer
        System.out.print("Uso (militar/civil): ");
        String uso = scanner.nextLine();

        Terrestre camioneta = new Terrestre(velActualTerrestre, velMaxTerrestre, llantas, uso);

        // Menu para crear moto acuática
        System.out.println("\n--- CREAR MOTO ACUÁTICA ---");
        System.out.print("Velocidad actual: ");
        int velActualAcuatica = scanner.nextInt();
        System.out.print("Velocidad máxima: ");
        int velMaxAcuatica = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer
        System.out.print("Tipo (superficie/submarino): ");
        String tipo = scanner.nextLine();
        System.out.print("Capacidad de pasajeros: ");
        int capacidad = scanner.nextInt();

        Acuatico motoAcuatica = new Acuatico(velActualAcuatica, velMaxAcuatica, tipo, capacidad);

        // Menú de operaciones
        int opcion;
        do {
            System.out.println("\n====== MENÚ PRINCIPAL ======");
            System.out.println("1. Operar Camioneta");
            System.out.println("2. Operar Moto Acuática");
            System.out.println("3. Mostrar información de vehículos");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    operarTerrestre(camioneta, scanner);
                    break;
                case 2:
                    operarAcuatico(motoAcuatica, scanner);
                    break;
                case 3:
                    System.out.println("\n--- INFORMACIÓN CAMIONETA ---");
                    camioneta.imprimir();
                    System.out.println("\n--- INFORMACIÓN MOTO ACUÁTICA ---");
                    motoAcuatica.imprimir();
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 4);

        scanner.close();
    }

    // Menu para operar el vehículo terrestre
    public static void operarTerrestre(Terrestre vehiculo, Scanner scanner) {
        System.out.println("\n--- OPERAR CAMIONETA ---");
        System.out.println("1. Acelerar");
        System.out.println("2. Frenar");
        System.out.println("3. Calcular revoluciones del motor");
        System.out.print("Seleccione una opción: ");
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese velocidad a acelerar: ");
                int velAcelerar = scanner.nextInt();
                vehiculo.acelerar(velAcelerar);
                break;
            case 2:
                System.out.print("Ingrese velocidad a frenar: ");
                int velFrenar = scanner.nextInt();
                vehiculo.frenar(velFrenar);
                break;
            case 3:
                System.out.print("Ingrese fuerza del motor: ");
                int fuerza = scanner.nextInt();
                System.out.print("Ingrese radio del motor: ");
                int radio = scanner.nextInt();
                int revoluciones = vehiculo.calcularRevolucionMotor(fuerza, radio);
                System.out.println("Revoluciones del motor: " + revoluciones);
                break;
            default:
                System.out.println("Opción no válida");
        }
    }

    // Menu para operar el vehículo acuático
    public static void operarAcuatico(Acuatico vehiculo, Scanner scanner) {
        System.out.println("\n--- OPERAR MOTO ACUÁTICA ---");
        System.out.println("1. Acelerar");
        System.out.println("2. Frenar");
        System.out.println("3. Calcular revoluciones del motor");
        System.out.println("4. Recomendar velocidad según viento");
        System.out.print("Seleccione una opción: ");
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Ingrese velocidad a acelerar: ");
                int velAcelerar = scanner.nextInt();
                vehiculo.acelerar(velAcelerar);
                break;
            case 2:
                System.out.print("Ingrese velocidad a frenar: ");
                int velFrenar = scanner.nextInt();
                vehiculo.frenar(velFrenar);
                break;
            case 3:
                System.out.print("Ingrese fuerza del motor: ");
                int fuerza = scanner.nextInt();
                System.out.print("Ingrese radio del motor: ");
                int radio = scanner.nextInt();
                int revoluciones = vehiculo.calcularRevolucionMotor(fuerza, radio);
                System.out.println("Revoluciones del motor: " + revoluciones);
                break;
            case 4:
                System.out.print("Ingrese velocidad del viento: ");
                int velocidadViento = scanner.nextInt();
                vehiculo.recomendarVelocidad(velocidadViento);
                break;
            default:
                System.out.println("Opción no válida");
        }
    }
}
