public class Cuentabancaria {
    String titular;
    double saldo;
    long numeroCuenta;  // se usa long porque usa mas de 32000

    void depositar(double cantidad) {
        saldo = saldo + cantidad;
    }

    void mostrarSaldo() {
        System.out.println("su saldo es: \n" + saldo);
    }
}
