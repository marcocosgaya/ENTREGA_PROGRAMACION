package Alumno;

public class Main {
    public static void main(String[] args) {
        Alumno ObjAlumno = new Alumno("juan", 8);
        Alumno ObjAlumno1 = new Alumno("pedro", 9);

        boolean resultado;
        boolean resultado1;



        ObjAlumno.esAprobado();
        ObjAlumno.MostrarInformacion();

        ObjAlumno1.MostrarInformacion();
        resultado = ObjAlumno1.esAprobado();
        System.out.println(resultado);


    }
}
