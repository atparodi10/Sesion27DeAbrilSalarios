package salarios.empresa;

import java.util.ArrayList;
import salarios.empelado.Empleado; // Corregido: Era Empleado, no Empelado

public class Empresa {
    private String nombreEmpresa;
    private ArrayList<Empleado> nomina;

    public Empresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
        this.nomina = new ArrayList<>();
    }

    public void contratar(Empleado e) {
        nomina.add(e);
    }

    public double calcularTotalPlanilla() {
        double total = 0;
        for (Empleado e : nomina) {
            total += e.calcularSalarioTotal();
        }
        return total;
    }

    public void mostrarNomina() {
        System.out.println("\n--- Nómina de la Empresa: " + nombreEmpresa + " ---");
        for (Empleado e : nomina) {
            e.mostrarDatos();
        }
    }
}