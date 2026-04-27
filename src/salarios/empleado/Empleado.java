package salarios.empelado;

public class Empleado {
    // Cambiamos a public o añadimos getters para que Main pueda leerlos
    public String nombre;
    public double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public void mostrarDatos() {
        System.out.println("Empleado: " + nombre + " | Salario Base: $" + salarioBase);
    }

    public double calcularBono() {
        return salarioBase * 0.10;
    }

    public double calcularSalarioTotal() {
        return salarioBase + calcularBono();
    }

    public boolean aplicaDescuento() {
        return salarioBase > 400;
    }
}