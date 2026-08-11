import java.util.Scanner;

public class Login {

    private static final String CLAVE_1 = "1A";
    private static final String CLAVE_2 = "2B";

    public static String autenticar(Scanner sc) {
        System.out.println("==================================================");
        System.out.println("     SISTEMA DE NOMINA - INSTITUCION SUPERIOR");
        System.out.println("==================================================");
        System.out.println("            Inicio de sesion");
        System.out.println("--------------------------------------------------");

        System.out.print("Nombre de usuario: ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("  Error: el nombre no puede estar vacio.");
            return autenticar(sc);
        }

        System.out.print("Clave            : ");
        String clave = sc.nextLine().trim();

        if (!clave.equals(CLAVE_1) && !clave.equals(CLAVE_2)) {
            System.out.println("  Error: clave incorrecta. Intente de nuevo.\n");
            return autenticar(sc);
        }

        System.out.println("\n  Bienvenido, " + nombre + "!");
        return nombre;
    }
}
