package Ejerciciocoche;
public class Coche {
    private String marca;
    private String modelo;
    private int velocidadMaxima;
    private String etiquetaEcologica;

    public Coche() {

    }


    public Coche(String marca, String modelo, int velocidadMaxima, String etiquetaEcologica) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadMaxima = velocidadMaxima;
        this.etiquetaEcologica = etiquetaEcologica;

    }

    //get y set
    public String getMarca() {
        return this.marca;

    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return this.modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getVelocidadMaxima() {
        return this.velocidadMaxima;
    }
    public void setVelocidadMaxima(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }
    public String getEtiquetaEcologica() {
        return this.etiquetaEcologica;
    }
    public void setEtiquetaEcologica(String etiquetaEcologica) {
        this.etiquetaEcologica = etiquetaEcologica;
    }
    public void mostrarInformacion() {
        System.out.println("Marca: " + this.getMarca());
        System.out.println("Modelo: " + this.getModelo());
        System.out.println("Etiqueta ecológica: " + this.getEtiquetaEcologica());
    }

    public Boolean comprobarZBE(String petiquetaEcologica) {
        if (petiquetaEcologica.equals("0") || petiquetaEcologica.equals("ECO")){
            return true;
        }else {
            return false;
        }


    }

    public int sobrepasarVelocidadMaxima(int velocidadMaxima) {
        int velocidadRecomendada=120;
        int iResultado= velocidadMaxima-velocidadRecomendada;
        return iResultado;
    }

    public void EjemploSinStatic(){
        System.out.println("Ejemplo Sin static");
    }

    public static void EjemploConStatic(){
        System.out.println("Ejemplo Con static");
    }

}