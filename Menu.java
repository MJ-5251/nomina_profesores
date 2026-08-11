import java.util.Scanner;

public class Menu {

    private Nomina nomina;
    private Scanner sc;
    private String usuario;

    public Menu(Scanner sc, String usuario) {
        this.nomina  = new Nomina();
        this.sc      = sc;
        this.usuario = usuario;
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n==================================================");
            System.out.println("   SISTEMA DE NOMINA  |  Usuario: " + usuario);
            System.out.println("==================================================");
            System.out.println("  1. Registrar profesor de catedra");
            System.out.println("  2. Registrar profesor de tiempo completo");
            System.out.println("  3. Consultar profesor por cedula");
            System.out.println("  4. Listar profesores de catedra");
            System.out.println("  5. Listar profesores de tiempo completo");
            System.out.println("  6. Listar todos los profesores");
            System.out.println("  7. Ver resumen de nomina");
            System.out.println("  8. Salir");
            System.out.println("--------------------------------------------------");

            opcion = Validaciones.pedirOpcion(sc, 1, 8);

            switch (opcion) {
                case 1: registrarCatedra();       break;
                case 2: registrarTiempoCompleto(); break;
                case 3: consultarPorCedula();      break;
                case 4: nomina.listarCatedra();    break;
                case 5: nomina.listarTiempoCompleto(); break;
                case 6: nomina.listarTodos();      break;
                case 7: nomina.imprimirResumen();  break;
                case 8:
                    System.out.println("\nCerrando sesion. Hasta pronto, " + usuario + "!");
                    break;
            }

        } while (opcion != 8);
    }

    private void registrarCatedra() {
        System.out.println("\n--- Registrar Profesor de Catedra ---");

        String cedula = Validaciones.pedirCedula(sc);
        if (nomina.existeCedula(cedula)) {
            System.out.println("  Error: ya existe un profesor con esa cedula.");
            return;
        }

        String nombre     = Validaciones.pedirNombre(sc, "Nombre completo");
        int antiguedad    = Validaciones.pedirEnteroPositivo(sc, "Años de antiguedad");
        String categoria  = Validaciones.pedirCategoria(sc);
        int horas         = Validaciones.pedirEnteroPositivo(sc, "Horas ensenadas");

        ProfesorCatedra p = new ProfesorCatedra(cedula, nombre, antiguedad, categoria, horas);
        nomina.agregarProfesor(p);

        System.out.println("\n  Profesor registrado exitosamente.");
        p.imprimirDetalle();
    }

    private void registrarTiempoCompleto() {
        System.out.println("\n--- Registrar Profesor de Tiempo Completo ---");

        String cedula = Validaciones.pedirCedula(sc);
        if (nomina.existeCedula(cedula)) {
            System.out.println("  Error: ya existe un profesor con esa cedula.");
            return;
        }

        String nombre      = Validaciones.pedirNombre(sc, "Nombre completo");
        int antiguedad     = Validaciones.pedirEnteroPositivo(sc, "Años de antiguedad");
        double salBasico   = Validaciones.pedirDouble(sc, "Salario basico");

        ProfesorTiempoCompleto p = new ProfesorTiempoCompleto(cedula, nombre, antiguedad, salBasico);
        nomina.agregarProfesor(p);

        System.out.println("\n  Profesor registrado exitosamente.");
        p.imprimirDetalle();
    }

    private void consultarPorCedula() {
        System.out.println("\n--- Consultar Profesor ---");
        String cedula = Validaciones.pedirCedula(sc);
        Profesor p = nomina.buscarPorCedula(cedula);
        if (p == null) {
            System.out.println("  No se encontro ningun profesor con cedula: " + cedula);
        } else {
            p.imprimirDetalle();
        }
    }
}
