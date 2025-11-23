package semaforo;

public class semaforo {
    private String color;


    public semaforo() {}

    public semaforo(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String cambiarColor(String pcolor){
        String resultado = "";
        switch (pcolor){
            case "Red": resultado = "A"; break;
            case "Amarillo": resultado = "V"; break;
            case "Verde": resultado = "R";  break;
            default: resultado = "error"; break;

        }return resultado;

    }

}
