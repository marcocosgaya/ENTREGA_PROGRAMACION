package producto;

public class Main {
    public static void main(String[] args) {
        producto objProducto = new producto("casa", 15, 10);
        objProducto.setPrecio(15);
        System.out.println("Precio " + objProducto.getPrecio());
        objProducto.vender(12);
        objProducto.MostrarInfo();
    }
}
