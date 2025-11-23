package cafetera;

public class cafetera {
    private int capacidadMaxima;
    private int capacidadActual;

    public cafetera() {}

    public cafetera(int capacidadMaxima, int capacidadActual) {
        this.capacidadMaxima = capacidadMaxima;
        this.capacidadActual = capacidadActual;

    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;

    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;

    }

    public int getCapacidadActual() {
        return capacidadActual;

    }

    public void setCapacidadActual(int capacidadActual) {
        this.capacidadActual = capacidadActual;
    }
    public  void ServirCafetera(int pCantidad){
    if (pCantidad>capacidadMaxima){
        System.out.println("no puedes servir tanto ");
    }else{
        this.capacidadActual= this.capacidadActual + pCantidad;
        System.out.println("Se ha servido la cafetera con " + pCantidad+ "ml");
        System.out.println("La capacodad actual es : " + this.capacidadActual);
    }


    }

    public void rellenarCafetera(int pCantidad){
        if(pCantidad+this.capacidadActual>this.capacidadMaxima){
            System.out.println("No se puede rellenar");
        }else{
            this.capacidadActual = pCantidad + capacidadActual;
            System.out.println("Se ha rellenado la cafetera "+pCantidad+" ml");
            System.out.println("La capacidad actual de la cafetera es: "+this.capacidadMaxima+"ml");
        }
    }




}
