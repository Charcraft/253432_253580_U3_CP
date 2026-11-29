package tramites;

import java.util.Scanner;

/**
 * Arranca el programa: crea el árbol y abre el menú.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            ArbolTramites arbol = new ArbolTramites();
            new MenuConsola(entrada, arbol).iniciar();
        }
    }
}
