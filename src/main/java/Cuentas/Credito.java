
package Cuentas;

/**
 *
 * @author sebai
 */
public class Credito extends Cuenta {
 private double saldo;

    public Credito(double saldo, double monto) {
        super(monto);
        this.saldo = saldo;
    }
    

    @Override
    public double depositar() {
    return 4;
    }
    
}
