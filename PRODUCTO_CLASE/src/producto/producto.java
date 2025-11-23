package producto;

public class producto {
    private String nombre;
    private int precio;
    private int cantidad;

    public producto(){}


    public producto(String nombre, int precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void modificarPrecio(int precio){
        this.precio = precio;
    }

    public void vender(int pcantidad){
        if (this.cantidad < pcantidad){
            System.out.println("Ha disminuido el stock en cantidad vendida");
        }else{
            this.cantidad = this.cantidad - pcantidad;
            System.out.println("El numero de productos restantes es: " + cantidad);

        }
    }

    public void MostrarInfo(){
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("nombre: " + nombre);

    }

   
}
