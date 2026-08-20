public class Pelicula {

    private String titulo;
    private int duracion;

    public Pelicula(String titulo, int duracion) {
        this.titulo = titulo;
        this.duracion = duracion;
    }

    public void mostrarDatos() {
        System.out.println("Película: " + titulo);
        System.out.println("Duración: " + duracion + " minutos");
    }

    public static int compararDuracion(Pelicula p1, Pelicula p2) {

        if (p1.duracion > p2.duracion) {
            return 1;
        } else if (p1.duracion < p2.duracion) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void mostrarComparacion(Pelicula p1, Pelicula p2) {

        int resultado = compararDuracion(p1, p2);

        if (resultado > 0) {
            System.out.println(p1.titulo + " dura más.");
        } else if (resultado < 0) {
            System.out.println(p2.titulo + " dura más.");
        } else {
            System.out.println("Las dos películas duran lo mismo.");
        }
    }

    public static void main(String[] args) {

        Pelicula p1 = new Pelicula("Película A", 120);
        Pelicula p2 = new Pelicula("Película B", 150);

        p1.mostrarDatos();
        p2.mostrarDatos();

        Pelicula.mostrarComparacion(p1, p2);
    }
}