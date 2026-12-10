/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problmea04;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author tiven
 */
public class Problmea04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String nombre;
        String cadena;
        int opcion;
        int contadorDeposito;
        int contadorRetiro;
        double saldo;
        double saldoInicial;
        double totalDeposito;
        double totalRetiro;
        double monto;
        cadena = "";
        contadorDeposito = 0;
        contadorRetiro = 0;
        totalDeposito = 0;
        totalRetiro = 0;

        System.out.println("Ingrese el nombre del usuario");
        nombre = entrada.nextLine();
        System.out.println("Ingrese el saldo inicial");
        saldo = entrada.nextDouble();
        saldoInicial = saldo;

        do {
            System.out.println("\nOPERACIONES BANCARIAS\n\n"
                    + "1. Consultar saldo\n"
                    + "2. Depositar dinero\n"
                    + "3. Retirar dinero\n"
                    + "4. Finalizar operaciones\n\n"
                    + "Seleccione una opcion:");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf("Saldo disponible: $%.2f\n", saldo);
                    break;
                case 2:
                    System.out.println("Ingrese la cantidad que va a depositar");
                    monto = entrada.nextDouble();
                    if (monto > 0) {
                        saldo = saldo + monto;
                        totalDeposito = totalDeposito + monto;
                        contadorDeposito = contadorDeposito + 1;
                        cadena = String.format("%sDeposito: $%.2f\n", cadena, monto);
                        System.out.printf("Deposito realizado\nNuevo saldo: $%.2f\n", saldo);
                    } else {
                        System.out.println("El valor debe ser mayor a cero");
                    }
                    break;
                case 3:
                    System.out.println("Ingrese la cantidad a retirar");
                    monto = entrada.nextDouble();
                    if (monto <= 0) {
                        System.out.println("El valor debe ser mayor a cero");
                    } else {
                        if (monto > saldo) {
                            System.out.println("Saldo insuficiente");

                        } else {
                            saldo = saldo - monto;
                            totalRetiro = totalRetiro + monto;
                            contadorRetiro = contadorRetiro + 1;
                            cadena = String.format("%sRetiro: $%.2f\n", cadena, monto);
                            System.out.printf("Retiro realizado\nNuevo saldo: $%.2f\n", saldo);
                        }
                    }
                    break;
                case 4:
                    System.out.println("Finalizando operaciones.");
                    break;
                default:
                    System.out.println("La opcion no es valida");
                    break;
            }
        } while (opcion != 4);

        System.out.printf("\nREPORTE DE OPERACIONES\n"
                + "Cliente: %s\n"
                + "Saldo inicial: $%.2f\n\n"
                + "%s\n"
                + "Depositos realizados: %d\n"
                + "Total depositado: $%.2f\n"
                + "Retiros realizados: %d\n"
                + "Total retirado: $%.2f\n"
                + "Saldo final: $%.2f\n",
                nombre, saldoInicial, cadena, contadorDeposito,
                totalDeposito, contadorRetiro, totalRetiro, saldo);
    }
}
