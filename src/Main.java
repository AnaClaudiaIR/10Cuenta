//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CuentaAhorros cuenta1 = new CuentaAhorros(123456789,3400.00,"Laura Fabiana",10);
        CuentaCorriente cuenta2 = new CuentaCorriente(987654321,230.67,"Elena Guerra",false);
        CuentaCorriente cuenta3 = new CuentaCorriente(274819645,-8.00,"Nina",true);

        cuenta1.mostrarInfo();
        cuenta2.mostrarInfo();
        cuenta3.mostrarInfo();
    }
}