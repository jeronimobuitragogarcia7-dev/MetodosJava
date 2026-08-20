public class Vehiculo {

    private String marca;
    private int velocidad;

    public Vehiculo(String marca, int velocidad) {
        this.marca = marca;
        this.velocidad = velocidad;
    }

    public void mostrarDatos() {
        System.out.println("Marca: " + marca);
        System.out.println("Velocidad máxima: " + velocidad + " km/h");
    }

    public static int compararVelocidad(Vehiculo v1, Vehiculo v2) {

        if (v1.velocidad > v2.velocidad) {
            return 1;
        } else if (v1.velocidad < v2.velocidad) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void mostrarComparacion(Vehiculo v1, Vehiculo v2) {

        int resultado = compararVelocidad(v1, v2);

        if (resultado > 0) {
            System.out.println(v1.marca + " es más rápido.");
        } else if (resultado < 0) {
            System.out.println(v2.marca + " es más rápido.");
        } else {
            System.out.println("Tienen la misma velocidad.");
        }
    }

    public static void main(String[] args) {

        Vehiculo v1 = new Vehiculo("Toyota", 180);
        Vehiculo v2 = new Vehiculo("BMW", 240);

        v1.mostrarDatos();
        v2.mostrarDatos();

        Vehiculo.mostrarComparacion(v1, v2);
    }
}