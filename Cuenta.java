public abstract class Cuenta {
    protected String numeroCuenta;
    protected Cliente cliente;
    protected double saldo;
    protected boolean activa;
    private static int totalCuentas = 0;

    public Cuenta(String numeroCuenta, Cliente cliente, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.cliente = cliente;
        this.saldo = saldoInicial;
        this.activa = true;
        totalCuentas++;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    protected boolean validarUsuario(String numeroUsuario) {
        return cliente.autenticarUsuario(numeroUsuario);
    }

    protected boolean validarRetiro(String numeroUsuario, String identificacion) {
        return validarUsuario(numeroUsuario) && cliente.validarIdentificacion(identificacion);
    }

    public static int getTotalCuentas() {
        return totalCuentas;
    }

    public abstract boolean depositar(String numeroUsuario, double monto);

    public abstract boolean retirar(String numeroUsuario, String identificacion, double monto);

    public abstract String obtenerTipoCuenta();

    public String obtenerResumen() {
        return obtenerTipoCuenta() + " " + numeroCuenta + " - Cliente: " + cliente.getNombre()
                + " - Saldo: $" + String.format("%.2f", saldo);
    }
}
