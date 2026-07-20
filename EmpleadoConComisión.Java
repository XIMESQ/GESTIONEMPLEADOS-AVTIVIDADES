//Uso de ´extends´ para aplicar Herencia (Activiad 3)
public class EmpleadosConComision extends Empleado {
    //Atributo exclusivo de la subclase
    private double ventasRealizadas;
    private double porcentajeComision;

    //Constructor que llama al constructor de la clase base usando ´super´ (Actividad 3)
    public EmpleadoConComision(String nombre, double salarioBase, double ventasRealizadas, double porcentajeComision) {
        super(nombre, salarioBase);
        this.ventasRealizadas = ventasRealizadas;
        this.porcentajeComision = porcentajeComision;
    }

    //Sobrescritura de metodo (Polimorfismo / Actividad 3)
    @Override
    public double calcularSalario() {
        double comision = ventasRealizadas * (porcentajeComision / 100);
        return getSalarioBase() +comision;
    }

    //Metodo exclusivo de la subclase 
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // Llama al metodo de la clase base
        System.out.println("Tipo: Ventas/Comision | Ventas: $" + ventasRealizadas + " | Total con Comision: $" + calcularSalario());
    }
}