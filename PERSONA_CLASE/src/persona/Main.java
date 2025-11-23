package persona;

public class Main {
    public static void main(String[] args) {
        persona persona1 = new persona("Marco", 18);
        persona persona2 = new persona("daka", 19);

        boolean resultado;
        boolean resultado1;



        persona1.esMayorDeEdad();
        persona1.mostrarInformacion();

        persona2.mostrarInformacion();
        resultado = persona2.esMayorDeEdad();
        System.out.println(resultado);

    }
}
