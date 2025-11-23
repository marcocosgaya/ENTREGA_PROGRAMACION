package alumno;

public class alumno {
    private String nombre;
    private String nombreAsignatura;
    private int notaParcial1Examen;
    private int notaParcial2Examen;
    private int notaExposicion;
    private int notaEjercicios;
    private int notaTrabajoClase;


    public alumno() {}

    public alumno(String nombre, String nombreAsignatura, int notaParcial1Examen, int notaParcial2Examen,int notaExposicion, int notaEjercicios, int notaTrabajoClase) {
        this.nombre = nombre;
        this.nombreAsignatura = nombreAsignatura;
        this.notaParcial1Examen = notaParcial1Examen;
        this.notaParcial2Examen = notaParcial2Examen;
        this.notaExposicion = notaExposicion;
        this.notaEjercicios = notaEjercicios;
        this.notaTrabajoClase = notaTrabajoClase;

    }

    public String getNombre() {
        return nombre;

    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public String getNombreAsignatura() {
        return nombreAsignatura;
    }
    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
    }


    public int getNotaParcial1Examen() {
        return notaParcial1Examen;

    }

    public void setNotaParcial1Examen(int notaParcial1Examen) {
        this.notaParcial1Examen = notaParcial1Examen;
    }

    public int getNotaParcial2Examen() {
        return notaParcial2Examen;

    }

    public void setNotaParcial2Examen(int notaParcial2Examen) {
        this.notaParcial2Examen = notaParcial2Examen;
    }

    public int getNotaExposicion() {
        return notaExposicion;
    }

    public void setNotaExposicion(int notaExposicion) {
        this.notaExposicion = notaExposicion;
    }

    public int getNotaEjercicios() {
        return notaEjercicios;
    }

    public void setNotaEjercicios(int notaEjercicios) {
        this.notaEjercicios = notaEjercicios;
    }

    public int getNotaTrabajoClase() {
        return notaTrabajoClase;
    }

    public void setNotaTrabajoClase(int notaTrabajoClase) {
        this.notaTrabajoClase = notaTrabajoClase;
    }


    public void insertarRegistro(String nombre, String nombreAsignatura, int notaParcial1Examen, int notaParcial2Examen, int notaExposicion, int notaEjercicios, int notaTrabajoClase) {
        this.nombre = nombre;
        this.nombreAsignatura = nombreAsignatura;
        this.notaParcial1Examen = notaParcial1Examen;
        this.notaParcial2Examen = notaParcial2Examen;
        this.notaExposicion = notaExposicion;
        this.notaEjercicios = notaEjercicios;
        this.notaTrabajoClase = notaTrabajoClase;


    }
}

