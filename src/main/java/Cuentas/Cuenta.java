
package Cuentas;

/**
 *
 * @author sebai
 */
public abstract class Cuenta {
    private double monto;

    public Cuenta(double monto) {
        this.monto = monto;
    }
    
    public abstract double depositar();
    //clase abstracta 

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
    
    
}
