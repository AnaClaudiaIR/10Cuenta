public class CuentaCorriente extends Cuenta{
    private boolean sobregiro;

    public CuentaCorriente(int numeroCuenta, double saldo, String titular, boolean sobregiro){
        super(numeroCuenta, saldo, titular);
        if (saldo < 0){
            this.sobregiro = true;
        } else {
            this.sobregiro = false;
        }
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();

        if (this.sobregiro){
            System.out.println("Saldo negativo." + " Sobregiro: " + sobregiro);
        } else {
            System.out.println("Saldo positivo." + " Sobregiro: " + sobregiro);
        }
    }
}
