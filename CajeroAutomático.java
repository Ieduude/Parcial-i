import java.util.Scanner;

public class CajeroAutomático {

    static Scanner entrada = new Scanner(System.in);

    static String titular = "Iván Eduardo del Cid Véliz";
    static String numeroCuenta = "20822";
    static final int PIN_CORRECTO = 2026;

    static double saldoInicial = 1000.00;
    static double saldo = saldoInicial;
    static final double COMISION = 10.00;

    static int depositosExitosos = 0;
    static double totalDepositado = 0.00;

    static int retirosExitosos = 0;
    static double totalRetirado = 0.00;

    static double totalComisiones = 0.00;

    static int operacionesRechazadas = 0;
    static int opcionesInvalidas = 0;

    public static void main(String[] args) {

        boolean accesoPermitido = validarAcceso();

        if (!accesoPermitido) {
            System.out.println("\nLa cuenta ha sido bloqueada durante esta sesión.");
            System.out.println("El programa finalizará.");
            return;
        }

        System.out.println("\n=================================");
        System.out.println("     ¡BIENVENIDO AL CAJERO!");
        System.out.println("=================================");
        System.out.println("Titular: " + titular);

        int opcion;

        do {
            mostrarMenu();

            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    consultarSaldo();
                    break;

                case 2:
                    depositar();
                    break;

                case 3:
                    System.out.println("\n--- RETIRO NORMAL ---");

                    System.out.print("Ingrese el monto a retirar: Q");
                    double montoNormal = entrada.nextDouble();

                    retirar(montoNormal);
                    break;

                case 4:
                    System.out.println("\n--- RETIRO CON COMISIÓN ---");

                    System.out.print("Ingrese el monto a retirar: Q");
                    double montoComision = entrada.nextDouble();

                    retirar(montoComision, COMISION);
                    break;

                case 5:
                    mostrarResumen();
                    break;

                case 6:
                    System.out.println("\nGenerando resumen final...");
                    mostrarResumen();

                    System.out.println("\n=================================");
                    System.out.println("   Gracias por utilizar el cajero");
                    System.out.println("        ¡Hasta pronto!");
                    System.out.println("=================================");
                    break;

                default:
                    opcionesInvalidas++;

                    System.out.println("\nOpción inexistente.");
                    System.out.println("La opción ingresada no es válida.");

                    continue;
            }

        } while (opcion != 6);

        entrada.close();
    }

    public static boolean validarAcceso() {

        // Se permiten máximo tres intentos
        for (int intento = 1; intento <= 3; intento++) {

            System.out.println("\n=================================");
            System.out.println("       CONTROL DE ACCESO");
            System.out.println("=================================");

            System.out.print("Ingrese su PIN: ");
            int pinIngresado = entrada.nextInt();

            if (pinIngresado == PIN_CORRECTO) {

                System.out.println("\nPIN correcto.");
                System.out.println("Acceso autorizado.");

                break;

            } else {

                int intentosRestantes = 3 - intento;

                if (intentosRestantes > 0) {
                    System.out.println("PIN incorrecto.");
                    System.out.println("Intentos restantes: " + intentosRestantes);
                } else {
                    System.out.println("PIN incorrecto.");
                    System.out.println("No quedan intentos.");
                }
            }

            if (intento == 3) {
                return false;
            }
        }

        return true;
    }

    public static void mostrarMenu() {

        System.out.println("\n=================================");
        System.out.println("        CAJERO AUTOMÁTICO");
        System.out.println("=================================");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Depositar dinero");
        System.out.println("3. Realizar retiro normal");
        System.out.println("4. Realizar retiro con comisión");
        System.out.println("5. Mostrar resumen de la sesión");
        System.out.println("6. Salir");
        System.out.println("=================================");
    }

    public static void consultarSaldo() {

        System.out.println("\n=================================");
        System.out.println("         CONSULTA DE SALDO");
        System.out.println("=================================");

        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.printf("Saldo disponible: Q%.2f%n", saldo);
    }

    public static void depositar() {

        double monto;

        while (true) {

            System.out.println("\n=================================");
            System.out.println("          DEPÓSITO");
            System.out.println("=================================");

            System.out.print("Ingrese el monto a depositar: Q");
            monto = entrada.nextDouble();

            if (monto <= 0) {

                System.out.println("El monto debe ser mayor que Q0.00.");
                System.out.println("Intente nuevamente.");

            } else if (monto > 5000) {

                System.out.println("El monto no puede superar Q5,000.00.");
                System.out.println("Intente nuevamente.");

            } else {

                double saldoAnterior = saldo;

                saldo = saldo + monto;

                depositosExitosos++;
                totalDepositado = totalDepositado + monto;

                System.out.println("\nDepósito realizado correctamente.");
                System.out.printf("Monto depositado: Q%.2f%n", monto);
                System.out.printf("Saldo anterior: Q%.2f%n", saldoAnterior);
                System.out.printf("Saldo actualizado: Q%.2f%n", saldo);

                break;
            }
        }
    }

    public static boolean retirar(double monto) {

        System.out.println("\nProcesando retiro normal...");

        if (monto <= 0) {

            System.out.println("Retiro rechazado.");
            System.out.println("La causa es que el monto debe ser mayor que Q0.00.");

            operacionesRechazadas++;
            return false;

        } else if (monto % 20 != 0) {

            System.out.println("Retiro rechazado.");
            System.out.println("La causa es que el monto debe ser múltiplo de Q20.00.");

            operacionesRechazadas++;
            return false;

        } else if (monto > 2000) {

            System.out.println("Retiro rechazado.");
            System.out.println("La causa es que el monto no puede superar Q2,000.00.");

            operacionesRechazadas++;
            return false;

        } else if (monto > saldo) {

            System.out.println("Retiro rechazado.");
            System.out.println("La causa es que el monto supera el saldo disponible.");

            operacionesRechazadas++;
            return false;

        } else {

            double saldoAnterior = saldo;

            saldo = saldo - monto;

            retirosExitosos++;
            totalRetirado = totalRetirado + monto;

            System.out.println("\nRetiro aprobado.");
            System.out.printf("Monto solicitado: Q%.2f%n", monto);
            System.out.printf("Saldo anterior: Q%.2f%n", saldoAnterior);
            System.out.printf("Total debitado: Q%.2f%n", monto);
            System.out.printf("Saldo actualizado: Q%.2f%n", saldo);

            return true;
        }
    }

    public static boolean retirar(double monto, double comision) {

        System.out.println("\nProcesando retiro con comisión...");

        if (monto <= 0) {

            System.out.println("Retiro rechazado.");
            System.out.println("La causa es que el monto debe ser mayor que Q0.00.");

            operacionesRechazadas++;
            return false;

        } else if (monto % 20 != 0) {

            System.out.println("Retiro rechazado.");
            System.out.println("La causa es que el monto debe ser múltiplo de Q20.00.");

            operacionesRechazadas++;
            return false;

        } else if (monto > 2000) {

            System.out.println("Retiro rechazado.");
            System.out.println("La causa es que el monto no puede superar Q2,000.00.");

            operacionesRechazadas++;
            return false;
        }

        double totalDebitado = monto + comision;

        if (totalDebitado > saldo) {

            System.out.println("Retiro rechazado.");
            System.out.println("La causa es que el saldo no cubre");
            System.out.printf("el monto solicitado más la comisión de Q%.2f.%n",
                    comision);

            operacionesRechazadas++;
            return false;

        } else {

            double saldoAnterior = saldo;

            saldo = saldo - totalDebitado;

            retirosExitosos++;
            totalRetirado = totalRetirado + monto;
            totalComisiones = totalComisiones + comision;

            System.out.println("\nRetiro aprobado.");
            System.out.printf("Monto solicitado: Q%.2f%n", monto);
            System.out.printf("Comisión: Q%.2f%n", comision);
            System.out.printf("Total debitado: Q%.2f%n", totalDebitado);
            System.out.printf("Saldo anterior: Q%.2f%n", saldoAnterior);
            System.out.printf("Saldo actualizado: Q%.2f%n", saldo);

            return true;
        }
    }

    public static void mostrarResumen() {

        System.out.println("\n=================================");
        System.out.println("       RESUMEN DE LA SESIÓN");
        System.out.println("=================================");

        System.out.printf("Saldo inicial: Q%.2f%n", saldoInicial);

        System.out.println("\n--- DEPÓSITOS ---");
        System.out.println("Cantidad de depósitos exitosos: " + depositosExitosos);
        System.out.printf("Total depositado: Q%.2f%n", totalDepositado);

        System.out.println("\n--- RETIROS ---");
        System.out.println("Cantidad de retiros exitosos: " + retirosExitosos);
        System.out.printf("Total entregado en retiros: Q%.2f%n", totalRetirado);

        System.out.println("\n--- COMISIONES ---");
        System.out.printf("Total cobrado en comisiones: Q%.2f%n",
                totalComisiones);

        System.out.println("\n--- OPERACIONES RECHAZADAS ---");
        System.out.println("Operaciones rechazadas: " + operacionesRechazadas);

        System.out.println("\n--- OPCIONES INVÁLIDAS ---");
        System.out.println("Opciones inexistentes: " + opcionesInvalidas);

        System.out.println("\n---------------------------------");
        System.out.printf("Saldo actual: Q%.2f%n", saldo);
        System.out.println("=================================");
    }
}
