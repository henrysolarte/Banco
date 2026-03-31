public class Cliente extends Persona {
    private String numeroUsuario;
    private String identificacion;
    private static int totalClientes = 0;

    public Cliente(int numero, String nombre, String numeroUsuario, String identificacion) {
        super(numero, nombre);
        this.numeroUsuario = numeroUsuario;
        this.identificacion = identificacion;
        totalClientes++;
    }

    public String getNumeroUsuario() {
        return numeroUsuario;
    }

    public boolean autenticarUsuario(String numeroUsuario) {
        return this.numeroUsuario.equals(numeroUsuario);
    }

    public boolean validarIdentificacion(String identificacion) {
        return this.identificacion.equals(identificacion);
    }

    public static int getTotalClientes() {
        return totalClientes;
    }

    @Override
    public String obtenerDescripcion() {
        return "Cliente No. " + numero + " - " + nombre + " - Usuario: " + numeroUsuario;
    }
}
