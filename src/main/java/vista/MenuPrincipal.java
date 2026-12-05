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
        while (true) {// ciclo infinito hasta que el usuario escriba un número entero válido
            System.out.println(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim()); // lo que lo saca del ciclo. trim le quita los
                                                                    // espacios a la netrade del usuario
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

    private LocalDate leerFecha(String mensaje) {// finciona parecido al leerEntero, pero para fechas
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
        return servicios[opcion - 1]; // retorna el servicio seleccionado por el usuario como string
    }

    private String leerMedicamento() {// para que el usuario seleccione un medicamento de la lista de medicamentos
                                      // disponibles en el sistema
        ListaGenerica<String> medicamentos = controlador.obtenerMedicamentos();

        if (medicamentos.estaVacia()) {
            throw new IllegalStateException("Error: no hay lotes registrados, no hay medicamentos para elegir.");
        }

        int opcion = 0;
        while (opcion < 1 || opcion > medicamentos.tamanio()) {
            System.out.println("Seleccione el medicamento:");
            for (int i = 0; i < medicamentos.tamanio(); i++) {
                System.out.println((i + 1) + ". " + medicamentos.obtener(i));
            }
            opcion = leerEntero("Opción: ");
            if (opcion < 1 || opcion > medicamentos.tamanio()) {
                System.out.println("Error: opción fuera de rango.");
            }
        }

        return medicamentos.obtener(opcion - 1);
    }  
       // inicio (David Santiago)

    private void armarDespacho() {
        String servicio = leerServicio();
        String medicamento = leerMedicamento();
        int cantidad = leerCantidad();

        Despacho d = controlador.armarDespacho(servicio, medicamento, cantidad);
        System.out.println("Despacho " + d.getCodigo() + " armado y en espera de confirmación.");
    }

    private void consultarDespachoAlSalir() {
    System.out.println();
    System.out.println("===== DESPACHO A SALIR =====");
    controlador.consultarDespachoAlSalir();
    System.out.println("Despachos en espera: " + controlador.contarDespachosPendientes());
    }

    private void confirmarDespacho() {
        controlador.confirmarDespacho();
        System.out.println("Despacho confirmado y registrado en el historial.");
    }

    private void anularDespacho() {
        controlador.anularDespacho();
        System.out.println("Despacho anulado. Las unidades volvieron a sus lotes.");
    }

    private void mostrarReporteDespachosConfirmados() {
        controlador.mostrarReporteDespachosConfirmados();
    }
  // fin de david santiago

    private void mostrarMenu() {
        System.out.println();
        System.out.println("===== FARMACIA HOSPITALARIA =====");
        System.out.println("1.  Registrar lote");
        System.out.println("2.  Consultar existencias de un medicamento");
        System.out.println("3.  Consultar stock bajo");
        System.out.println("4.  Retirar lotes vencidos");
        System.out.println("5.  Reporte FEFO");
        System.out.println("6.  Inventario alfabético");
        System.out.println("7.  Lotes con mayor existencia");
        System.out.println("8.  Armar despacho");
        System.out.println("9.  Consultar despacho a salir");
        System.out.println("10. Confirmar despacho");
        System.out.println("11. Anular despacho");
        System.out.println("12. Reporte de despachos confirmados");
        System.out.println("0.  Salir");
    }
    // final chicangana

}
