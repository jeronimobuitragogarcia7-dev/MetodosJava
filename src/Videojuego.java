public class Videojuego {

    private String nombre;
    private int horas;

    public Videojuego(String nombre, int horas) {
        this.nombre = nombre;
        this.horas = horas;
    }

    public void mostrarDatos() {
        System.out.println("Videojuego: " + nombre);
        System.out.println("Horas de juego: " + horas);
    }

    public static int compararHoras(Videojuego v1, Videojuego v2) {

        if (v1.horas > v2.horas) {
            return 1;
        } else if (v1.horas < v2.horas) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void mostrarComparacion(Videojuego v1, Videojuego v2) {

        int resultado = compararHoras(v1, v2);

        if (resultado > 0) {
            System.out.println(v1.nombre + " requiere más horas.");
        } else if (resultado < 0) {
            System.out.println(v2.nombre + " requiere más horas.");
        } else {
            System.out.println("Los dos videojuegos requieren las mismas horas.");
        }
    }

    public static void main(String[] args) {

        Videojuego v1 = new Videojuego("Minecraft", 100);
        Videojuego v2 = new Videojuego("Mario", 40);

        v1.mostrarDatos();
        v2.mostrarDatos();

        Videojuego.mostrarComparacion(v1, v2);
    }
}