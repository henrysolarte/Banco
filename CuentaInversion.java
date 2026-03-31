public class CuentaInversion extends Cuenta {
    private static final double MONTO_INICIAL_MINIMO = 25000.0;
    private static final double SALDO_MINIMO = 10000.0;
    private static int totalCuentasInversion = 0;

    public CuentaInversion(String numeroCuenta, Cliente cliente, double saldoInicial) {
        super(numeroCuenta, cliente, saldoInicial);
        if (saldoInicial < MONTO_INICIAL_MINIMO) {
            throw new IllegalArgumentException("La cuenta de inversion requiere un monto inicial de $25,000.");
        }
        totalCuentasInversion++;
    }

    @Override
    public boolean depositar(String numeroUsuario, double monto) {
        if (!activa || !validarUsuario(numeroUsuario) || monto <= 0) {
            return false;
        }

        saldo += monto;
        return true;
    }

    @Override
    public boolean retirar(String numeroUsuario, String identificacion, double monto) {
        return retirar(numeroUsuario, identificacion, monto, false);
    }

    public boolean retirar(String numeroUsuario, String identificacion, double monto, boolean cancelarCuenta) {
        if (!activa || !validarRetiro(numeroUsuario, identificacion) || monto <= 0 || monto > saldo) {
            return false;
        }

        if (cancelarCuenta && monto == saldo) {
            saldo = 0;
            activa = false;
            return true;
        }

        if ((saldo - monto) < SALDO_MINIMO) {
            return false;
        }

        saldo -= monto;
        return true;
    }

    public static double getMontoInicialMinimo() {
        return MONTO_INICIAL_MINIMO;
    }

    public static int getTotalCuentasInversion() {
        return totalCuentasInversion;
    }

    @Override
    public String obtenerTipoCuenta() {
        return "Cuenta de inversion";
    }
}
