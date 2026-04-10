public class EmpleadoPorHoras extends Empleado {

    private int horasTrabajadas;
    private double valorHora;

    public EmpleadoPorHoras(String nombre, String identificacion, int horasTrabajadas, double valorHora) {
        super(nombre, identificacion);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * valorHora;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Empleado por Horas: " + nombre);
    }
}