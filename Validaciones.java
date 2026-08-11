import java.util.Scanner;

public class Validaciones {

    // Solo letras y espacios (recursivo)
    public static boolean soloLetras(String texto, int index) {
        if (index == texto.length()) return true;
        char c = texto.charAt(index);
        if (!Character.isLetter(c) && c != ' ') return false;
        return soloLetras(texto, index + 1);
    }

    // Solo digitos (recursivo)
    public static boolean soloNumeros(String texto, int index) {
        if (index == texto.length()) return true;
        if (!Character.isDigit(texto.charAt(index))) return false;
        return soloNumeros(texto, index + 1);
    }

    // Pedir texto solo letras
    public static String pedirNombre(Scanner sc, String campo) {
        System.out.print(campo + ": ");
        String valor = sc.nextLine().trim();
        if (valor.isEmpty() || !soloLetras(valor, 0)) {
            System.out.println("  Error: solo se permiten letras y espacios.");
            return pedirNombre(sc, campo);
        }
        return valor;
    }

    // Pedir cedula (solo numeros)
    public static String pedirCedula(Scanner sc) {
        System.out.print("Cedula: ");
        String valor = sc.nextLine().trim();
        if (valor.isEmpty() || !soloNumeros(valor, 0)) {
            System.out.println("  Error: la cedula solo debe contener numeros.");
            return pedirCedula(sc);
        }
        return valor;
    }

    // Pedir entero positivo
    public static int pedirEnteroPositivo(Scanner sc, String campo) {
        System.out.print(campo + ": ");
        String valor = sc.nextLine().trim();
        if (!soloNumeros(valor, 0) || valor.isEmpty()) {
            System.out.println("  Error: ingrese un numero entero positivo.");
            return pedirEnteroPositivo(sc, campo);
        }
        return Integer.parseInt(valor);
    }

    // Pedir double positivo
    public static double pedirDouble(Scanner sc, String campo) {
        System.out.print(campo + ": ");
        try {
            double valor = Double.parseDouble(sc.nextLine().trim());
            if (valor <= 0) {
                System.out.println("  Error: el valor debe ser mayor a 0.");
                return pedirDouble(sc, campo);
            }
            return valor;
        } catch (NumberFormatException e) {
            System.out.println("  Error: ingrese un valor numerico valido.");
            return pedirDouble(sc, campo);
        }
    }

    // Pedir categoria C1-C4
    public static String pedirCategoria(Scanner sc) {
        System.out.print("Categoria (C1/C2/C3/C4): ");
        String valor = sc.nextLine().trim().toUpperCase();
        if (!valor.equals("C1") && !valor.equals("C2") &&
            !valor.equals("C3") && !valor.equals("C4")) {
            System.out.println("  Error: categoria invalida. Opciones: C1, C2, C3, C4.");
            return pedirCategoria(sc);
        }
        return valor;
    }

    // Pedir opcion de menu
    public static int pedirOpcion(Scanner sc, int min, int max) {
        System.out.print("Opcion: ");
        try {
            int opcion = Integer.parseInt(sc.nextLine().trim());
            if (opcion < min || opcion > max) {
                System.out.println("  Error: ingrese una opcion entre " + min + " y " + max + ".");
                return pedirOpcion(sc, min, max);
            }
            return opcion;
        } catch (NumberFormatException e) {
            System.out.println("  Error: ingrese un numero valido.");
            return pedirOpcion(sc, min, max);
        }
    }
}
