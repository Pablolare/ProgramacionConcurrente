package Objetos;

import java.util.concurrent.Callable;

public class CajeroCallable extends Cajero implements Callable<String> {

    public CajeroCallable(CuentaCripto cuentaAsociada, String numeroCajero, boolean operacionDeRetiro, double cantidadDinero) {
        super(cuentaAsociada, numeroCajero, operacionDeRetiro, cantidadDinero);
    }

    @Override
    public String call() throws Exception {
        StringBuilder mensajeResultado = new StringBuilder();

        if (operacionDeRetiro) {
            boolean retiroCompletado = cuentaAsociada.retirar(cantidadDinero, numeroCajero);
            if (retiroCompletado) {
                mensajeResultado.append("Retiro exitoso de ").append(cantidadDinero).append(" unidades");
            } else {
                mensajeResultado.append("Retiro fallido - Fondos insuficientes");
            }
        } else {
            cuentaAsociada.depositar(cantidadDinero, numeroCajero);
            mensajeResultado.append("Depósito realizado por ").append(cantidadDinero).append(" unidades");
        }

        return mensajeResultado.toString();
    }
}