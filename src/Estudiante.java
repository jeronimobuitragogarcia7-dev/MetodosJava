public class Estudiante {

    private String nombre;
    private double nota;

    public Estudiante(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public void mostrarDatos() {
        System.out.println("Estudiante: " + nombre);
        System.out.println("Nota: " + nota);
    }

    public static int compararNotas(Estudiante e1, Estudiante e2) {
        if (e1.nota > e2.nota) {
            return 1;
        } else if (e1.nota < e2.nota) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void mostrarComparacion(Estudiante e1, Estudiante e2) {

        int resultado = compararNotas(e1, e2);

        if (resultado > 0) {
            System.out.println(e1.nombre + " tiene una nota mayor.");
        } else if (resultado < 0) {
            System.out.println(e2.nombre + " tiene una nota mayor.");
        } else {
            System.out.println("Los dos tienen la misma nota.");
        }
    }

    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Juan", 4.5);
        Estudiante e2 = new Estudiante("Pedro", 3.8);

        e1.mostrarDatos();
        e2.mostrarDatos();

        Estudiante.mostrarComparacion(e1, e2);
    }
}