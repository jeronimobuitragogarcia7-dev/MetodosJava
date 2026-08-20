public class Empleado {

    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public void mostrarDatos() {
        System.out.println("Empleado: " + nombre);
        System.out.println("Salario: $" + salario);
    }

    public static int compararSalarios(Empleado e1, Empleado e2) {

        if (e1.salario > e2.salario) {
            return 1;
        } else if (e1.salario < e2.salario) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void mostrarComparacion(Empleado e1, Empleado e2) {

        int resultado = compararSalarios(e1, e2);

        if (resultado > 0) {
            System.out.println(e1.nombre + " tiene mayor salario.");
        } else if (resultado < 0) {
            System.out.println(e2.nombre + " tiene mayor salario.");
        } else {
            System.out.println("Los dos empleados tienen el mismo salario.");
        }
    }

    public static void main(String[] args) {

        Empleado e1 = new Empleado("Laura", 2500000);
        Empleado e2 = new Empleado("Pedro", 3000000);

        e1.mostrarDatos();
        e2.mostrarDatos();

        Empleado.mostrarComparacion(e1, e2);
    }
}