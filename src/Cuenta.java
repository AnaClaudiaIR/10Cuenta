public class Cuenta {
    private int numeroCuenta;
    private double saldo;
    private String titular;

    public Cuenta(int numeroCuenta, double saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void mostrarInfo(){
        System.out.println("====INFORMACIÓN SOBRE CUENTA====");
        System.out.println("Numero de cuenta: " + numeroCuenta);
        System.out.println("Saldo: " + saldo);
        System.out.println("Titular: " + titular);
    }
}
