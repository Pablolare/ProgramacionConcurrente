package Objetos;

public class CuentaCripto {
    private double saldoActual;

    public CuentaCripto(double saldoInicial) {
        this.saldoActual = saldoInicial;
    }

    public synchronized boolean retirar(double cantidadARetirar, String numeroCajero) {
        System.out.println("Cajero " + numeroCajero + " solicita retirar: " + cantidadARetirar);

        if (this.saldoActual < cantidadARetirar) {
            System.out.println("Fondos insuficientes para cajero " + numeroCajero +
                    " (disponible: " + this.saldoActual + ")");
            return false;
        }

        try {
            Thread.sleep(2000);
            this.saldoActual -= cantidadARetirar;
            System.out.println("Retiro completado: " + cantidadARetirar +
                    " | Saldo restante: " + this.saldoActual);
            return true;
        } catch (InterruptedException excepcion) {
            Thread.currentThread().interrupt();
            System.err.println("Operación interrumpida en cajero " + numeroCajero);
            return false;
        }
    }

    public synchronized boolean depositar(double cantidadADepositar, String numeroCajero) {
        System.out.println("Cajero " + numeroCajero + " realiza depósito de: " + cantidadADepositar);

        try {
            Thread.sleep(2000);
            this.saldoActual += cantidadADepositar;
            System.out.println("Depósito exitoso: " + cantidadADepositar +
                    " | Saldo actualizado: " + this.saldoActual);
            return true;
        } catch (InterruptedException excepcion) {
            Thread.currentThread().interrupt();
            System.err.println("Operación interrumpida en cajero " + numeroCajero);
            return false;
        }
    }

    public synchronized double getSaldo() {
        return this.saldoActual;
    }
}