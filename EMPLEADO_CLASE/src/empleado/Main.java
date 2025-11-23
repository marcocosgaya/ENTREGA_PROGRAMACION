package empleado;

public class Main {
    public static void main(String[] args) {
        empleado objEmpleado = new empleado("Marco",  1500);
        objEmpleado.aplicarIncremento(50);
        System.out.println("Sueldo: " + objEmpleado.getSueldo());
        objEmpleado.mostrarDatos();
    }
}
