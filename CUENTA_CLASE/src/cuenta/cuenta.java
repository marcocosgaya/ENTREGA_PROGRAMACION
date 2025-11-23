package cuenta;

public class cuenta {
    public double saldo;


    public cuenta(){}


    public cuenta(double saldo){
        this.saldo = saldo;

    }

    public double getSaldo(){
        return 100;
    }
    public void setSaldo(double saldo) {
        if (saldo > 0) {
            System.out.println("Tienes: " + saldo);
        }else  {
            System.out.println("El saldo no puede ser Negativo");
        }
        this.saldo = saldo;
    }

    public void mostrarInformacion(){
        System.out.println("Saldo: " + this.saldo);
    }



}
