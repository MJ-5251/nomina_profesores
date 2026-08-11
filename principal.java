import java.util.Scanner;

public class principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Login
        String usuario = Login.autenticar(sc);

        // Menu principal
        Menu menu = new Menu(sc, usuario);
        menu.mostrarMenu();

        sc.close();
    }
}
