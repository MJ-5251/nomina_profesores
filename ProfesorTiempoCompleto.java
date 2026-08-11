public class ProfesorTiempoCompleto extends Profesor {
    private double salarioBasico;

    private static final double DOS_SALARIOS_MINIMOS = 1757000 * 2;
    private static final double SUBSIDIO_TRANSPORTE  = 250000;

    public ProfesorTiempoCompleto(String cedula, String nombre, int aniosAntiguedad, double salarioBasico) {
        super(cedula, nombre, aniosAntiguedad);
        this.salarioBasico = salarioBasico;
    }

    public double getSalarioBasico() { return salarioBasico; }

    public boolean aplicaSubsidioTransporte() {
        return salarioBasico < DOS_SALARIOS_MINIMOS;
    }

    @Override
    public double calcularSalarioBase() {
        if (aplicaSubsidioTransporte()) {
            return salarioBasico + SUBSIDIO_TRANSPORTE;
        }
        return salarioBasico;
    }

    @Override
    public String getTipo() {
        return "Tiempo Completo";
    }

    @Override
    public void imprimirDetalle() {
        double base         = calcularSalarioBase();
        double salud        = calcularDescuentoSalud(base);
        double pension      = calcularDescuentoPension(base);
        double netoSinBono  = base - salud - pension;
        double bonificacion = calcularBonificacion(netoSinBono);
        double neto         = netoSinBono + bonificacion;

        System.out.println("--------------------------------------------------");
        System.out.println("Cedula           : " + getCedula());
        System.out.println("Nombre           : " + getNombre());
        System.out.println("Tipo             : " + getTipo());
        System.out.println("Antiguedad       : " + getAniosAntiguedad() + " anios");
        System.out.println("Salario basico   : $" + String.format("%,.2f", salarioBasico));
        if (aplicaSubsidioTransporte()) {
            System.out.println("Subsidio transporte: $" + String.format("%,.2f", 250000.0));
        }
        System.out.println("Salario base     : $" + String.format("%,.2f", base));
        System.out.println("Descuento salud  : $" + String.format("%,.2f", salud));
        System.out.println("Descuento pension: $" + String.format("%,.2f", pension));
        System.out.println("Bonificacion     : $" + String.format("%,.2f", bonificacion));
        System.out.println("SALARIO NETO     : $" + String.format("%,.2f", neto));
        System.out.println("--------------------------------------------------");
    }
}
