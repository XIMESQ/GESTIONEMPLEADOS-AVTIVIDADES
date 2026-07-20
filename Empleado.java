public class Empleado {
    //Atributos (Actividad 2)
    private String nombre;
    private double salarioBase;

    //Constructor (Actividad 2)
    public Empleado (String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    //Metodos / Getters t Setters (Actividad 2)
    public String getNombre() {
        return nombre;
    }

    public double getSalarioBase() {
        return salarioBase
    }

    //Metodo para calcular el salario (sera sobrescrito en la Actividad 3)
    public double calcularSalario() {
        return salarioBase;
    }

    public void mostrarInformacion() {
        System.out.println("Empleado: " + nombre + " | Salario Base: $" + salarioBase);
    }
}