package Objetos;

public class Cajero implements Runnable {
    protected final CuentaCripto cuentaAsociada;
    protected final String numeroCajero;
    protected final boolean operacionDeRetiro;
    protected final double cantidadDinero;

    public Cajero(CuentaCripto cuentaAsociada, String numeroCajero, boolean operacionDeRetiro, double cantidadDinero) {
        this.cuentaAsociada = cuentaAsociada;
        this.numeroCajero = numeroCajero;
        this.operacionDeRetiro = operacionDeRetiro;
        this.cantidadDinero = cantidadDinero;
    }

    @Override
    public void run() {
        if (operacionDeRetiro) {
            cuentaAsociada.retirar(cantidadDinero, numeroCajero);
        } else {
            cuentaAsociada.depositar(cantidadDinero, numeroCajero);
        }
    }
}