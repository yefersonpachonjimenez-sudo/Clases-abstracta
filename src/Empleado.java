public abstract class Empleado implements Pagable {

    protected String nombre;
    protected String identificacion;

    public Empleado(String nombre, String identificacion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
    }

    public abstract void mostrarDatos();
}