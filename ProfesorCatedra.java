public class ProfesorCatedra extends Profesor {
    private String categoria; // C1, C2, C3, C4
    private int horas;

    public ProfesorCatedra(String cedula, String nombre, int añosAntiguedad, String categoria, int horas) {
        super(cedula, nombre, añosAntiguedad);
        this.categoria = categoria.toUpperCase();
        this.horas = horas;
    }

    public String getCategoria() { return categoria; }
    public int getHoras()        { return horas; }

    public double getValorHora() {
        switch (categoria) {
            case "C1": return 60000;
            case "C2": return 50000;
            case "C3": return 40000;
            case "C4": return 30000;
            default:   return 0;
        }
    }

    @Override
    public double calcularSalarioBase() {
        return getValorHora() * horas;
    }

    @Override
    public String getTipo() {
        return "Catedra (" + categoria + ")";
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
        System.out.println("Antiguedad       : " + getañosAntiguedad() + " años");
        System.out.println("Categoria        : " + categoria + " ($" + String.format("%,.2f", getValorHora()) + "/hora)");
        System.out.println("Horas ensenadas  : " + horas);
        System.out.println("Salario base     : $" + String.format("%,.2f", base));
        System.out.println("Descuento salud  : $" + String.format("%,.2f", salud));
        System.out.println("Descuento pension: $" + String.format("%,.2f", pension));
        System.out.println("Bonificacion     : $" + String.format("%,.2f", bonificacion));
        System.out.println("SALARIO NETO     : $" + String.format("%,.2f", neto));
        System.out.println("--------------------------------------------------");
    }
}
