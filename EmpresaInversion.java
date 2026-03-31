public class EmpresaInversion {
    private String claveCasaInversionista;
    private String nombreEmpresa;
    private String nivelRiesgo;
    private double confiabilidad;
    private double porcentajeRetornoAnual;
    private double montoMinimoInversion;
    private int plazoMeses;
    private static int totalEmpresas = 0;

    public EmpresaInversion(String claveCasaInversionista, String nombreEmpresa, String nivelRiesgo,
            double confiabilidad, double porcentajeRetornoAnual, double montoMinimoInversion, int plazoMeses) {
        this.claveCasaInversionista = claveCasaInversionista;
        this.nombreEmpresa = nombreEmpresa;
        this.nivelRiesgo = nivelRiesgo;
        this.confiabilidad = confiabilidad;
        this.porcentajeRetornoAnual = porcentajeRetornoAnual;
        this.montoMinimoInversion = montoMinimoInversion;
        this.plazoMeses = plazoMeses;
        totalEmpresas++;
    }

    public String evaluarPerfil() {
        if (confiabilidad >= 90 && "Bajo".equalsIgnoreCase(nivelRiesgo)) {
            return "Recomendada para clientes conservadores";
        }
        if (confiabilidad >= 75) {
            return "Recomendada para clientes con tolerancia media al riesgo";
        }
        return "Recomendada solo para clientes con perfil agresivo";
    }

    public static int getTotalEmpresas() {
        return totalEmpresas;
    }

    public String obtenerResumen() {
        return "Casa inversionista " + claveCasaInversionista + " - " + nombreEmpresa
                + " - Riesgo: " + nivelRiesgo
                + " - Retorno anual: " + porcentajeRetornoAnual + "%"
                + " - Inversion minima: $" + String.format("%.2f", montoMinimoInversion)
                + " - Plazo: " + plazoMeses + " meses";
    }
}
