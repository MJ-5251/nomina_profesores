public abstract class Profesor {
    private String cedula;
    private String nombre;
    private int añosAntiguedad;

    public Profesor(String cedula, String nombre, int añosAntiguedad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.añosAntiguedad = añosAntiguedad;
    }

    // Getters
    public String getCedula()         { return cedula; }
    public String getNombre()         { return nombre; }
    public int getañosAntiguedad()    { return añosAntiguedad; }

    // Metodo abstracto: cada tipo calcula su salario base
    public abstract double calcularSalarioBase();

    // Bonificacion por antiguedad sobre salario neto
    public double calcularBonificacion(double salarioNeto) {
        if (añosAntiguedad > 10) return salarioNeto * 0.10;
        if (añosAntiguedad >= 5) return salarioNeto * 0.05;
        if (añosAntiguedad > 3)  return salarioNeto * 0.03;
        return 0;
    }

    // Descuentos fijos para todos
    public double calcularDescuentoSalud(double salarioBase) {
        return salarioBase * 0.04;
    }

    public double calcularDescuentoPension(double salarioBase) {
        return salarioBase * 0.0375;
    }

    // Calculo completo de nomina
    public double calcularSalarioNeto() {
        double base       = calcularSalarioBase();
        double salud      = calcularDescuentoSalud(base);
        double pension    = calcularDescuentoPension(base);
        double neto       = base - salud - pension;
        double bonificacion = calcularBonificacion(neto);
        return neto + bonificacion;
    }

    public abstract String getTipo();

    public void imprimirDetalle() {
        double base         = calcularSalarioBase();
        double salud        = calcularDescuentoSalud(base);
        double pension      = calcularDescuentoPension(base);
        double netoSinBono  = base - salud - pension;
        double bonificacion = calcularBonificacion(netoSinBono);
        double neto         = netoSinBono + bonificacion;

        System.out.println("--------------------------------------------------");
        System.out.println("Cedula          : " + cedula);
        System.out.println("Nombre          : " + nombre);
        System.out.println("Tipo            : " + getTipo());
        System.out.println("Antiguedad      : " + añosAntiguedad + " años");
        System.out.println("Salario base    : $" + String.format("%,.2f", base));
        System.out.println("Descuento salud : $" + String.format("%,.2f", salud));
        System.out.println("Descuento pension: $" + String.format("%,.2f", pension));
        System.out.println("Bonificacion    : $" + String.format("%,.2f", bonificacion));
        System.out.println("SALARIO NETO    : $" + String.format("%,.2f", neto));
        System.out.println("--------------------------------------------------");
    }
}
