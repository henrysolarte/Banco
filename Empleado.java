public class Empleado extends Persona {
    private String identificacionEmpleado;
    private String puesto;
    private double salario;
    private int antiguedadAnios;
    private static int totalEmpleados = 0;

    public Empleado(int numero, String nombre, String identificacionEmpleado, String puesto, double salario,
            int antiguedadAnios) {
        super(numero, nombre);
        this.identificacionEmpleado = identificacionEmpleado;
        this.puesto = puesto;
        this.salario = salario;
        this.antiguedadAnios = antiguedadAnios;
        totalEmpleados++;
    }

    public int calcularDiasVacaciones() {
        int dias = 5 + Math.max(0, antiguedadAnios - 1) * 2;
        return Math.min(dias, 20);
    }

    public String getPuesto() {
        return puesto;
    }

    public double getSalario() {
        return salario;
    }

    public static int getTotalEmpleados() {
        return totalEmpleados;
    }

    @Override
    public String obtenerDescripcion() {
        return "Empleado No. " + numero + " - " + nombre + " - Puesto: " + puesto
                + " - ID: " + identificacionEmpleado;
    }
}
