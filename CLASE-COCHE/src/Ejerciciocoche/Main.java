package Ejerciciocoche;

public class Main {
    public static void main(String[] args) {
        Coche Coche1 = new Coche();
        Coche1.setMarca("Audi");
        Coche1.mostrarInformacion();
        boolean bresultadoZBE = Coche1.comprobarZBE(Coche1.getEtiquetaEcologica());
        System.out.println("Cumple mi coche con la ZBE?" + bresultadoZBE);

        int resultadoVelocidad = Coche1.sobrepasarVelocidadMaxima(Coche1.getVelocidadMaxima());
        System.out.println("Velocidad maxima: " + resultadoVelocidad);

        Coche1.EjemploSinStatic();
        Coche.EjemploConStatic();
    }
}
