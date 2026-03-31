public class CuentaAhorro extends Cuenta {
    private double porcentajeAhorroAnual;
    private boolean primerDepositoRealizado;
    private static final double PRIMER_DEPOSITO_OBLIGATORIO = 1000.0;
    private static final double SALDO_MINIMO = 500.0;
    private static int totalCuentasAhorro = 0;

    public CuentaAhorro(String numeroCuenta, Cliente cliente, double porcentajeAhorroAnual) {
        super(numeroCuenta, cliente, 0);
        this.porcentajeAhorroAnual = porcentajeAhorroAnual;
        this.primerDepositoRealizado = false;
        totalCuentasAhorro++;
    }

    @Override
    public boolean depositar(String numeroUsuario, double monto) {
        if (!activa || !validarUsuario(numeroUsuario) || monto <= 0) {
            return false;
        }

        if (!primerDepositoRealizado) {
            if (monto != PRIMER_DEPOSITO_OBLIGATORIO) {
                return false;
            }
            primerDepositoRealizado = true;
        }

        saldo += monto;
        return true;
    }

    @Override
    public boolean retirar(String numeroUsuario, String identificacion, double monto) {
        if (!activa || !validarRetiro(numeroUsuario, identificacion) || monto <= 0) {
            return false;
        }

        if ((saldo - monto) < SALDO_MINIMO) {
            return false;
        }

        saldo -= monto;
        return true;
    }

    public void calcularInteresMensual() {
        double interesMensual = saldo * (porcentajeAhorroAnual / 100.0) / 12.0;
        saldo += interesMensual;
    }

    public static double getSaldoMinimo() {
        return SALDO_MINIMO;
    }

    public static int getTotalCuentasAhorro() {
        return totalCuentasAhorro;
    }

    @Override
    public String obtenerTipoCuenta() {
        return "Cuenta de ahorro";
    }
}
