package herencia;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Datos para CuentaAhorros
        System.out.print("Ingresa el titular de la cuenta de ahorros: ");
        String titularAhorro = scanner.nextLine();

        System.out.print("Ingresa el saldo: ");
        Long saldoAhorro = scanner.nextLong();

        System.out.print("Ingresa el número de cuenta: ");
        Long numeroAhorro = scanner.nextLong();

        System.out.print("Ingresa la tasa de interés: ");
        Long tasaInteres = scanner.nextLong();
        scanner.nextLine(); // Limpiar el buffer

        CuentaAhorros cuentaAhorro = new CuentaAhorros(titularAhorro, saldoAhorro, numeroAhorro, tasaInteres);
        cuentaAhorro.getInformacion();

        System.out.print("Ingresa el titular de la cuenta corriente: ");
        String titularCorriente = scanner.nextLine();

        System.out.print("Ingresa el saldo: ");
        Long saldoCorriente = scanner.nextLong();

        System.out.print("Ingresa el número de cuenta: ");
        Long numeroCorriente = scanner.nextLong();

        System.out.print("Ingresa el límite de sobregiro: ");
        Long sobregiro = scanner.nextLong();

        CuentaCorriente cuentaCorriente = new CuentaCorriente(titularCorriente, saldoCorriente, numeroCorriente, sobregiro);
        cuentaCorriente.getInformacion();

        scanner.close();
    }
}