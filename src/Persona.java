public class Persona {

    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }

    public static Persona mayor(Persona p1, Persona p2) {

        if (p1.edad > p2.edad) {
            return p1;
        } else {
            return p2;
        }
    }

    public static void mostrarMayor(Persona p1, Persona p2) {

        Persona mayor = mayor(p1, p2);

        System.out.println("La persona mayor es: " + mayor.nombre);
    }

    public static void main(String[] args) {

        Persona p1 = new Persona("Carlos", 20);
        Persona p2 = new Persona("Andrés", 25);

        p1.mostrarDatos();
        p2.mostrarDatos();

        Persona.mostrarMayor(p1, p2);
    }
}