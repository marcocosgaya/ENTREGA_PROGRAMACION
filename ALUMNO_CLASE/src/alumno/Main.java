package alumno;

public class Main {
    public static void main(String[] args) {
        alumno objAlumno = new alumno();
        objAlumno.insertarRegistro("Marco", "Matematicas", 8, 6, 7, 4,2);
        switch () {
            case 1: System.out.println("insertar Registro"); break;
            case 2: System.out.println("Modificar Registro"); break;
            case 3: System.out.println("Eliminar Registro"); break;
            case 4: System.out.println("Calcular nota primera evaluacion"); break;

        }



    }
}
