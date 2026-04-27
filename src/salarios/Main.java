package salarios;

import salarios.empelado.Empleado;
import salarios.empresa.Empresa;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Inicializamos los objetos base
        // Nota: Para este ejemplo usamos un empleado base que se va actualizando
        Empleado empleado = null;
        Empresa miEmpresa = new Empresa("Soluciones UAM");
        Scanner entrada = new Scanner(System.in);

        String opc, datos;
        String pantalla = "\n1. Registrar Empleado\n2. Ver Detalle y Bono\n3. Calcular Planilla Empresa\n4. Salir\nIngrese una opción: ";

        do {
            System.out.print(pantalla);
            opc = entrada.nextLine();

            switch (opc) {
                case "1" -> {
                    System.out.print("Ingrese el nombre del empleado: ");
                    String nombre = entrada.nextLine();

                    System.out.print("Ingrese el salario base: ");
                    try {
                        double sueldo = Double.parseDouble(entrada.nextLine());
                        // Creamos la instancia con los datos ingresados
                        empleado = new Empleado(nombre, sueldo);
                        // Lo contratamos en la empresa de una vez
                        miEmpresa.contratar(empleado);
                        System.out.println("¡Empleado registrado y contratado exitosamente!");
                    } catch (NumberFormatException e) {
                        System.out.println("ERROR. El salario debe ser un número válido.");
                    }
                }

                case "2" -> {
                    if (empleado != null) {
                        System.out.println("\n" + "=".repeat(5) + " DETALLE DE EMPLEADO " + "=".repeat(5));
                        empleado.mostrarDatos();
                        System.out.println("Bono calculado (10%): $" + empleado.calcularBono());
                        System.out.println("Salario Total: $" + empleado.calcularSalarioTotal());

                        // Aplicamos la lógica de la actividad
                        verificarDescuento(empleado);
                        System.out.println("=".repeat(30));
                    } else {
                        System.out.println("ERROR. Primero debe registrar un empleado en la opción 1.");
                    }
                }

                case "3" -> {
                    System.out.println("\n" + "=".repeat(5) + " REPORTE DE EMPRESA " + "=".repeat(5));
                    miEmpresa.mostrarNomina();
                    System.out.println("TOTAL A PAGAR (PLANILLA): $" + miEmpresa.calcularTotalPlanilla());
                    System.out.println("=".repeat(30));
                }

                case "4" -> {
                    System.out.println("Saliendo del sistema de recursos humanos...");
                }

                default -> System.out.println("Opción no válida. Intente nuevamente.");
            }

        } while (!opc.equals("4"));

        entrada.close();
    }

    public static void verificarDescuento(Empleado e) {
        if (e.aplicaDescuento()) {
            System.out.println("ESTADO: Aplica para descuento de renta.");
        } else {
            System.out.println("ESTADO: Exento de descuento de renta.");
        }
    }
}