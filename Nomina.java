import java.util.LinkedList;

public class Nomina {
    private LinkedList<Profesor> profesores;

    public Nomina() {
        this.profesores = new LinkedList<>();
    }

    public void agregarProfesor(Profesor p) {
        profesores.add(p);
    }

    public boolean existeCedula(String cedula) {
        for (Profesor p : profesores) {
            if (p.getCedula().equals(cedula)) return true;
        }
        return false;
    }

    public Profesor buscarPorCedula(String cedula) {
        for (Profesor p : profesores) {
            if (p.getCedula().equals(cedula)) return p;
        }
        return null;
    }

    public void listarTodos() {
        if (profesores.isEmpty()) {
            System.out.println("No hay profesores registrados.");
            return;
        }
        System.out.println("==================================================");
        System.out.println("           NOMINA DE PROFESORES");
        System.out.println("==================================================");
        for (Profesor p : profesores) {
            p.imprimirDetalle();
        }
    }

    public void listarCatedra() {
        System.out.println("==================================================");
        System.out.println("        PROFESORES DE CATEDRA");
        System.out.println("==================================================");
        int count = 0;
        for (Profesor p : profesores) {
            if (p instanceof ProfesorCatedra) {
                p.imprimirDetalle();
                count++;
            }
        }
        if (count == 0) System.out.println("No hay profesores de catedra registrados.");
    }

    public void listarTiempoCompleto() {
        System.out.println("==================================================");
        System.out.println("      PROFESORES DE TIEMPO COMPLETO");
        System.out.println("==================================================");
        int count = 0;
        for (Profesor p : profesores) {
            if (p instanceof ProfesorTiempoCompleto) {
                p.imprimirDetalle();
                count++;
            }
        }
        if (count == 0) System.out.println("No hay profesores de tiempo completo registrados.");
    }

    public void imprimirResumen() {
        if (profesores.isEmpty()) {
            System.out.println("No hay profesores registrados.");
            return;
        }
        double totalNomina      = 0;
        double totalCatedra     = 0;
        double totalTiempoCompleto = 0;
        int countCatedra        = 0;
        int countTiempoCompleto = 0;

        for (Profesor p : profesores) {
            double neto = p.calcularSalarioNeto();
            totalNomina += neto;
            if (p instanceof ProfesorCatedra) {
                totalCatedra += neto;
                countCatedra++;
            } else if (p instanceof ProfesorTiempoCompleto) {
                totalTiempoCompleto += neto;
                countTiempoCompleto++;
            }
        }

        System.out.println("==================================================");
        System.out.println("            RESUMEN DE NOMINA");
        System.out.println("==================================================");
        System.out.println("Profesores de catedra     : " + countCatedra);
        System.out.println("  Total pago catedra      : $" + String.format("%,.2f", totalCatedra));
        System.out.println("Profesores tiempo completo: " + countTiempoCompleto);
        System.out.println("  Total pago tiempo comp. : $" + String.format("%,.2f", totalTiempoCompleto));
        System.out.println("--------------------------------------------------");
        System.out.println("TOTAL NOMINA              : $" + String.format("%,.2f", totalNomina));
        System.out.println("==================================================");
    }

    public int getTotalProfesores() {
        return profesores.size();
    }
}
