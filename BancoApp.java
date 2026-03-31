public class BancoApp {
    private static final String LINEA = "--------------------------------------------------";

    public static void main(String[] args) {
        Cliente cliente1 = new Cliente(1, "Laura Diaz", "laura01", "CC123");
        Cliente cliente2 = new Cliente(2, "Carlos Ruiz", "carlos02", "CC456");

        Empleado cajero = new Empleado(101, "Marta Gomez", "EMP001", "Cajero", 2200000, 1);
        Empleado supervisor = new Empleado(102, "Juan Perez", "EMP002", "Supervisor", 3800000, 8);

        CuentaAhorro ahorro = new CuentaAhorro("AH-1001", cliente1, 6.0);
        CuentaInversion inversion = new CuentaInversion("INV-9001", cliente2, 30000);

        EmpresaInversion empresa1 = new EmpresaInversion("CASA-01", "Capital Seguro", "Bajo", 95, 8.5, 12000, 12);
        EmpresaInversion empresa2 = new EmpresaInversion("CASA-02", "Riesgo Plus", "Alto", 70, 18.0, 25000, 24);

        System.out.println("SISTEMA DEL BANCO");
        System.out.println(LINEA);

        Persona[] personas = { cliente1, cliente2, cajero, supervisor };
        System.out.println("POLIMORFISMO CON PERSONAS");
        for (Persona persona : personas) {
            System.out.println(persona.obtenerDescripcion());
        }

        System.out.println(LINEA);
        System.out.println("CUENTA DE AHORRO");
        mostrarResultado("Primer deposito invalido de $800",
                ahorro.depositar("laura01", 800));
        mostrarResultado("Primer deposito valido de $1000",
                ahorro.depositar("laura01", 1000));
        mostrarResultado("Segundo deposito de $700",
                ahorro.depositar("laura01", 700));
        mostrarResultado("Retiro invalido por identificacion incorrecta",
                ahorro.retirar("laura01", "CC000", 300));
        mostrarResultado("Retiro invalido porque deja menos de $500",
                ahorro.retirar("laura01", "CC123", 1300));
        mostrarResultado("Retiro valido de $900",
                ahorro.retirar("laura01", "CC123", 900));
        ahorro.calcularInteresMensual();
        System.out.println("Saldo final con interes mensual aplicado: $" + String.format("%.2f", ahorro.getSaldo()));

        System.out.println(LINEA);
        System.out.println("CUENTA DE INVERSION");
        mostrarResultado("Deposito de $5000",
                inversion.depositar("carlos02", 5000));
        mostrarResultado("Retiro invalido porque deja menos de $10000",
                inversion.retirar("carlos02", "CC456", 26000));
        mostrarResultado("Retiro valido de $12000",
                inversion.retirar("carlos02", "CC456", 12000));
        mostrarResultado("Cancelacion y retiro total del saldo restante",
                inversion.retirar("carlos02", "CC456", inversion.getSaldo(), true));
        System.out.println("Saldo final cuenta de inversion: $" + String.format("%.2f", inversion.getSaldo()));

        System.out.println(LINEA);
        System.out.println("EMPLEADOS");
        System.out.println(cajero.obtenerDescripcion() + " - Vacaciones: " + cajero.calcularDiasVacaciones() + " dias");
        System.out.println(supervisor.obtenerDescripcion() + " - Vacaciones: " + supervisor.calcularDiasVacaciones() + " dias");

        System.out.println(LINEA);
        System.out.println("EMPRESAS DE INVERSION");
        System.out.println(empresa1.obtenerResumen());
        System.out.println("Perfil sugerido: " + empresa1.evaluarPerfil());
        System.out.println(empresa2.obtenerResumen());
        System.out.println("Perfil sugerido: " + empresa2.evaluarPerfil());

        System.out.println(LINEA);
        System.out.println("POLIMORFISMO CON CUENTAS");
        Cuenta[] cuentas = { ahorro, inversion };
        for (Cuenta cuenta : cuentas) {
            System.out.println(cuenta.obtenerResumen());
        }

        System.out.println(LINEA);
        System.out.println("VARIABLES Y METODOS DE CLASE");
        System.out.println("Total personas: " + Persona.getTotalPersonas());
        System.out.println("Total clientes: " + Cliente.getTotalClientes());
        System.out.println("Total empleados: " + Empleado.getTotalEmpleados());
        System.out.println("Total cuentas: " + Cuenta.getTotalCuentas());
        System.out.println("Total cuentas de ahorro: " + CuentaAhorro.getTotalCuentasAhorro());
        System.out.println("Total cuentas de inversion: " + CuentaInversion.getTotalCuentasInversion());
        System.out.println("Saldo minimo cuenta ahorro: $" + CuentaAhorro.getSaldoMinimo());
        System.out.println("Monto inicial minimo inversion: $" + CuentaInversion.getMontoInicialMinimo());
        System.out.println("Total empresas de inversion: " + EmpresaInversion.getTotalEmpresas());
    }

    public static void mostrarResultado(String operacion, boolean resultado) {
        System.out.println(operacion + ": " + (resultado ? "Operacion exitosa" : "Operacion rechazada"));
    }
}
