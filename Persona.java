public abstract class Persona {
    protected int numero;
    protected String nombre;
    private static int totalPersonas = 0;

    public Persona(int numero, String nombre) {
        this.numero = numero;
        this.nombre = nombre;
        totalPersonas++;
    }

    public int getNumero() {
        return numero;
    }

    public String getNombre() {
        return nombre;
    }

    public static int getTotalPersonas() {
        return totalPersonas;
    }

    public abstract String obtenerDescripcion();
}
