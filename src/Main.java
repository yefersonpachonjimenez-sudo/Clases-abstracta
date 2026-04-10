public class Main {
    public static void main(String[] args) {

        Empleado emp1 = new EmpleadoTiempoCompleto("Juan", "123", 2000000);
        Empleado emp2 = new EmpleadoPorHoras("Ana", "456", 40, 20000);

        emp1.mostrarDatos();
        System.out.println("Pago: " + emp1.calcularPago());

        emp2.mostrarDatos();
        System.out.println("Pago: " + emp2.calcularPago());
    }
}