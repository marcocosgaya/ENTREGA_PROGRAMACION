package alumno;

public class alumno {
    private int nota;


    public alumno() {}
    public alumno(int nota) {
        this.nota = nota;
    }

    public int getNota() {return this.nota;}

    public void setNota(double nota) {
        if (nota > 0 && nota < 100) {
            System.out.println("Alumno: nota=" + nota);
        }else{
            System.out.println("Tu nota no es valida" );
        }
    }
}
