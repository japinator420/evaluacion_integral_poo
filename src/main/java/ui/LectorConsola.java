package ui;

import model.Personaje.TipoClase;

import java.math.BigDecimal;
import java.util.Scanner;

public class LectorConsola {
    private final Scanner scanner;

    public LectorConsola(Scanner scanner) {
        this.scanner = scanner;
    }

    public String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            if (!entrada.isEmpty()) {
                return entrada;
            }
            System.out.println("Entrada vacía. Intenta de nuevo.");
        }
    }

    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }

    public BigDecimal leerBigDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim().replace(',', '.');
            try {
                return new BigDecimal(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número decimal válido.");
            }
        }
    }

    public TipoClase leerTipoClase() {
        TipoClase[] clases = TipoClase.values();
        while (true) {
            System.out.println("Selecciona una clase:");
            for (int i = 0; i < clases.length; i++) {
                System.out.printf("  %d. %s%n", i + 1, clases[i].name());
            }
            int opcion = leerEntero("Opción: ");
            if (opcion >= 1 && opcion <= clases.length) {
                return clases[opcion - 1];
            }
            System.out.println("Opción fuera de rango.");
        }
    }
}
