package cilindro;

public class Main {
    public static void main(String[] args) {
        cilindro objCilindro = new cilindro(5, 5);
        objCilindro.calcularVolumen();
        System.out.println(objCilindro.calcularVolumen());
        objCilindro.calcularAreaLateral();
        System.out.println(objCilindro.calcularAreaLateral());
        objCilindro.mostrarMedidas();

    }
}
