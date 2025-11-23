package semaforo;

public class Main {
    public static void main(String[] args) {
        //1º Instanciar objeto.
        semaforo objSemaforo = new semaforo();
        //2º Asigno valores a mi atributo.
        objSemaforo.setColor("Rojo");
        System.out.println(objSemaforo.getColor());
        String colorNuevo = objSemaforo.cambiarColor(objSemaforo.getColor());
        System.out.println(colorNuevo);
        System.out.println(objSemaforo.getColor());

    }
}
