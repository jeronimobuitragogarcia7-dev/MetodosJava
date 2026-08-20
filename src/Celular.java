public class Celular {

    private String marca;
    private double precio;

    public Celular(String marca, double precio) {
        this.marca = marca;
        this.precio = precio;
    }

    public void mostrarDatos() {
        System.out.println("Marca: " + marca);
        System.out.println("Precio: $" + precio);
    }

    public static int compararPrecios(Celular c1, Celular c2) {

        if (c1.precio > c2.precio) {
            return 1;
        } else if (c1.precio < c2.precio) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void mostrarComparacion(Celular c1, Celular c2) {

        int resultado = compararPrecios(c1, c2);

        if (resultado > 0) {
            System.out.println(c1.marca + " es más costoso.");
        } else if (resultado < 0) {
            System.out.println(c2.marca + " es más costoso.");
        } else {
            System.out.println("Los dos celulares cuestan lo mismo.");
        }
    }

    public static void main(String[] args) {

        Celular c1 = new Celular("Samsung", 1200000);
        Celular c2 = new Celular("Xiaomi", 900000);

        c1.mostrarDatos();
        c2.mostrarDatos();

        Celular.mostrarComparacion(c1, c2);
    }
}