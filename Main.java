public class Main {
    public static void main(String[] args) {
        Systems.out.println("--- Prueba de Actividad Formativa 2 ---");
        //Instanciacion de objeto de la clase base
        Empleado empNormal = new Empleado("Ana Lopez", 5000.0);
        empNormal.mostrarInformacion();

        Systems.out.println("/n--- Prueba de Avtividad Formativa 3 (Herencia) ---");
        //Instanciacion de objeto de la subclase
        EmpleadoConComision empVentas = new EmpleadoConComision("Carlos Perez", 4000.0, 15000.0, 10.0);
        empVentas.mostrarInformacion();
    }
}