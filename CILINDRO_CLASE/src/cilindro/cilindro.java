package cilindro;

public class cilindro {
    private double radio;
    private double altura;


    public cilindro() {}

    public cilindro(double radio, double altura) {
        this.radio = radio;
        this.altura = altura;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;

    }

    public double calcularVolumen(){
        double volumen;
        volumen = Math.PI *(radio*radio)* altura;
        return volumen;
    }

    public double calcularAreaLateral(){
        double areaLateral;
        areaLateral = Math.PI * 2 * radio*altura;
        return areaLateral;
    }

    public void mostrarMedidas(){
        System.out.println("Radio: "+radio);
        System.out.println("Altura: "+altura);
        System.out.println("Area Lateral: "+calcularAreaLateral());
        System.out.println("Volumen: "+calcularVolumen());


    }


}
