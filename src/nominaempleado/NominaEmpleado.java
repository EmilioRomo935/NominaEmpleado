/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nominaempleado;

/**
 *
 * @author emilioromo147
 */
import java.util.Scanner;

public class NominaEmpleado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Primer empleado
        System.out.println("Ingrese los datos del primer empleado:");
        System.out.print("Nombre: ");
        String nombre1 = scanner.nextLine();

        System.out.print("Apellido: ");
        String apellido1 = scanner.nextLine();

        System.out.print("Salario mensual: ");
        double salario1 = scanner.nextDouble();
        scanner.nextLine(); // Limpiar buffer

        Empleado empleado1 = new Empleado(nombre1, apellido1, salario1);

        // Segundo empleado
        System.out.println("\nIngrese los datos del segundo empleado:");
        System.out.print("Nombre: ");
        String nombre2 = scanner.nextLine();

        System.out.print("Apellido: ");
        String apellido2 = scanner.nextLine();

        System.out.print("Salario mensual: ");
        double salario2 = scanner.nextDouble();

        Empleado empleado2 = new Empleado(nombre2, apellido2, salario2);

        // Mostrar información
        System.out.println("\nInformación del primer empleado:");
        empleado1.mostrarInformacion();

        System.out.println("\nInformación del segundo empleado:");
        empleado2.mostrarInformacion();

        scanner.close();
    }
}




    

