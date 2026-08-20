public class Libro {

    private String titulo;
    private int paginas;

    public Libro(String titulo, int paginas) {
        this.titulo = titulo;
        this.paginas = paginas;
    }

    public void mostrarDatos() {
        System.out.println("Título: " + titulo);
        System.out.println("Páginas: " + paginas);
    }

    public static int compararPaginas(Libro l1, Libro l2) {

        if (l1.paginas > l2.paginas) {
            return 1;
        } else if (l1.paginas < l2.paginas) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void mostrarComparacion(Libro l1, Libro l2) {

        int resultado = compararPaginas(l1, l2);

        if (resultado > 0) {
            System.out.println(l1.titulo + " tiene más páginas.");
        } else if (resultado < 0) {
            System.out.println(l2.titulo + " tiene más páginas.");
        } else {
            System.out.println("Los dos libros tienen la misma cantidad de páginas.");
        }
    }

    public static void main(String[] args) {

        Libro l1 = new Libro("El Principito", 120);
        Libro l2 = new Libro("Don Quijote", 500);

        l1.mostrarDatos();
        l2.mostrarDatos();

        Libro.mostrarComparacion(l1, l2);
    }
}