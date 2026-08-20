public class Producto {

    private double precio;
    private String nombreProducto;

    public Producto(double precio, String nombreProducto) {
        this.precio = precio;
        this.nombreProducto = nombreProducto;
    }

    public void mostrarFactura() {
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Precio: $" + precio);
    }

    public static int compararPrecios(Producto p1, Producto p2) {
        if (p1.precio > p2.precio) {
            return 1;
        } else if (p1.precio < p2.precio) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void mostrarComparacion(Producto p1, Producto p2) {
        int resultado = compararPrecios(p1, p2);

        if (resultado > 0) {
            System.out.println(p1.nombreProducto + " es más caro que "
                    + p2.nombreProducto);
        } else if (resultado < 0) {
            System.out.println(p1.nombreProducto + " es más barato que "
                    + p2.nombreProducto);
        } else {
            System.out.println("Tienen el mismo precio.");
        }
    }

    public static void main(String[] args) {

        Producto p1 = new Producto(50000, "Teclado");
        Producto p2 = new Producto(30000, "Mouse");

        p1.mostrarFactura();
        p2.mostrarFactura();

        Producto.mostrarComparacion(p1, p2);
    }
}