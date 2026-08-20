public class CuentaBancaria {

    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void mostrarDatos() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: $" + saldo);
    }

    public static int compararSaldo(CuentaBancaria c1, CuentaBancaria c2) {

        if (c1.saldo > c2.saldo) {
            return 1;
        } else if (c1.saldo < c2.saldo) {
            return -1;
        } else {
            return 0;
        }
    }

    public static void mostrarComparacion(
            CuentaBancaria c1, CuentaBancaria c2) {

        int resultado = compararSaldo(c1, c2);

        if (resultado > 0) {
            System.out.println(c1.titular + " tiene más dinero.");
        } else if (resultado < 0) {
            System.out.println(c2.titular + " tiene más dinero.");
        } else {
            System.out.println("Las dos cuentas tienen el mismo saldo.");
        }
    }

    public static void main(String[] args) {

        CuentaBancaria c1 =
                new CuentaBancaria("Jerónimo", 1500000);

        CuentaBancaria c2 =
                new CuentaBancaria("Carlos", 900000);

        c1.mostrarDatos();
        c2.mostrarDatos();

        CuentaBancaria.mostrarComparacion(c1, c2);
    }
}