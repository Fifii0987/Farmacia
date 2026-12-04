package vista;

import controladores.ControladorFarmacia;
import estructuras.lista.ListaGenerica;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MenuPrincipal {
    // inicio chicangana
    private Scanner scanner;// uno solo por menu, se reutiliza
    private ControladorFarmacia controlador;// uno solo por menu

    public MenuPrincipal() {
        this.scanner = new Scanner(System.in);// significa que va a leer lo que el usuario escriba en la consola
        this.controlador = new ControladorFarmacia();
    }

    private int leerEntero(String mensaje) {
        while (true) {//ciclo infinito hasta que el usuario escriba un número entero válido
            System.out.println(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim()); // lo que lo saca del ciclo. trim le quita los espacios a la netrade del usuario
            } catch (NumberFormatException e) {
                System.out.println("Error: debe escribir un número entero.");
            }
        }
    }

    private String leerTexto(String mensaje) {
        while (true) {
            System.out.println(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Error: el texto no puede estar vacío.");
        }
    }

    private LocalDate leerFecha(String mensaje) {//finciona parecido al leerEntero, pero para fechas 
        while (true) {
            System.out.println(mensaje + " (aaaa-mm-dd): ");
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Error: formato inválido. Ejemplo: 2026-12-01");
            }
        }
    }

    private int leerCantidad() {
        int cantidad = leerEntero("Cantidad de unidades: ");
        while (cantidad <= 0) {
            System.out.println("Error: la cantidad debe ser mayor que 0.");
            cantidad = leerEntero("Cantidad de unidades: ");
        }
        return cantidad;
    }

    private String leerServicio() {
        String[] servicios = { "Urgencias", "Pediatría", "Cuidados intermedios", "UCI" };
        System.out.println("Seleccione el servicio:");
        for (int i = 0; i < servicios.length; i++) {
            System.out.println((i + 1) + ". " + servicios[i]);
        }
        int opcion = leerEntero("Opción: ");
        while (opcion < 1 || opcion > servicios.length) {
            System.out.println("Error: opción fuera de rango.");
            opcion = leerEntero("Opción: ");
        }
        return servicios[opcion - 1];
    }

}
