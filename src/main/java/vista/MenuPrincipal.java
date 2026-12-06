package vista;

import controladores.ControladorFarmacia;
import modelos.Lote;
import modelos.Despacho;
import estructuras.lista.ListaGenerica;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MenuPrincipal {

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            try {
                switch (opcion) {
                    case 1:
                        opcionRegistrarLote();
                        break;
                    case 2:
                        opcionConsultarExistencias();
                        break;
                    case 3:
                        opcionConsultarStockBajo();
                        break;
                    case 4:
                        opcionRetirarVencidos();
                        break;
                    case 5:
                        opcionReporteFEFO();
                        break;
                    case 6:
                        opcionInventarioAlfabetico();
                        break;
                    case 7:
                        opcionLotesMayorExistencia();
                        break;
                    case 8:
                        armarDespacho();
                        break;
                    case 9:
                        consultarDespachoAlSalir();
                        break;
                    case 10:
                        confirmarDespacho();
                        break;
                    case 11:
                        anularDespacho();
                        break;
                    case 12:
                        mostrarReporteDespachosConfirmados();
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Error: opción no válida. Elija un número entre 0 y 12.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 0);
    }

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
                                                                    // espacios a la entrada del usuario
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

    private LocalDate leerFecha(String mensaje) {// funciona parecido al leerEntero, pero para fechas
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

    // inicio (David Santiago)

    private void armarDespacho() {
        String servicio = leerServicio();
        String medicamento = leerMedicamento();
        int cantidad = leerCantidad();
        LocalDate fechaD = leerFecha("Fecha del despacho");

        Despacho d = controlador.armarDespacho(servicio, medicamento, cantidad, fechaD);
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

    // inicio persona b
    private void opcionRegistrarLote() {
        System.out.println("\n---------REGISTRAR NUEVO LOTE---------\n");
        String codigo = leerTexto("Ingrese el codigo del lote: ");
        String medicamento = leerTexto("Ingrese el nombre del medicamento: ");
        int cantidad = leerCantidad();
        LocalDate fechaVencimiento = leerFecha("Ingrese la fecha de vencimiento: ");
        try {
            Lote nuevoLote = new Lote(codigo, medicamento, cantidad, fechaVencimiento);
            controlador.registrarLote(nuevoLote);
            System.out.println("Lote registrado exitosamente: " + nuevoLote);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void opcionConsultarExistencias() {
        System.out.println("\n---------EXISTENCIAS---------\n");
        try {
            String medicamento = leerMedicamento();
            controlador.ConsultarExistencias(medicamento);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

      private void opcionConsultarStockBajo() { //imprimir con un ciclo en el menú 
    System.out.println("\n---------STOCK BAJO---------\n");
    int n = leerEntero("Ingrese el limite minimo de unidades: ");
    try {
        ListaGenerica<Lote> resultado = controlador.consultarStockBajo(n);
        if (!resultado.estaVacia()) {
            for (int i = 0; i < resultado.tamanio(); i++) {
                Lote l = resultado.obtener(i);
                System.out.println((i + 1) + ". " + l.getMedicamento()
                        + " | Código: " + l.getCodigo()
                        + " | Unidades: " + l.getCantidad()
                        + " | Vence: " + l.getFechaVencimiento());
            }
        } else {
            System.out.println("No hay lotes bajo ese limite");
        }
    } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
    }
}

    private void opcionRetirarVencidos() {
        System.out.println("\n---------RETIRACION DE VENCIDOS---------\n");
        LocalDate fechaC = leerFecha("Ingrese la fecha de corte");
        try {
            int resultado = controlador.retirarVencidos(fechaC);
            System.out.println("Se retiraron: " + resultado);

        } catch (IllegalArgumentException e) {
            System.out.println("Error :" + e.getMessage());
        }
    }

    private void opcionReporteFEFO() {
        System.out.println("\n---------REPORTE FEFO---------\n");
        try {
            controlador.generarReporteFEFO();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void opcionInventarioAlfabetico() { //imprimir con un ciclo en el menú
    System.out.println("\n---------INVENTARIO ALFABETICO---------\n");
    try {
        ListaGenerica<Lote> lotesOrdenados = controlador.consultarInventarioAlfabetico();

        for (int i = 0; i < lotesOrdenados.tamanio(); i++) {
            Lote l = lotesOrdenados.obtener(i);
            System.out.println((i + 1) + ". " + l.getMedicamento()
                    + " | Código: " + l.getCodigo()
                    + " | Unidades: " + l.getCantidad()
                    + " | Vence: " + l.getFechaVencimiento());
        }
    } catch (IllegalStateException e) {
        System.out.println("Error: " + e.getMessage());
    }
}
  

    private void opcionLotesMayorExistencia() {
        System.out.println("\n---------LOTES CON MAYOR EXISTENCIA---------\n");
        try {
            ListaGenerica<Lote> lotes = controlador.lotesMayorExistencia();
            lotes.imprimirLista();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // fin persona b

    public void pruebaMenu() {

        // ================== PERSONA 1 ==================
        // Paso 1: registrar L01 a L05 y luego otro L03 (el segundo debe rechazarse)
        // Paso 2: existencias de Acetaminofén 500 mg (esperado: 250)
        // Paso 3: stock bajo con n = 20 (esperado: L04)
        // Paso 14: anular despacho (D-002 se anula, L02 vuelve a 80, al frente D-003, 1
        // en cola)
        // Paso 17: retirar vencidos con corte 2026-12-20 (esperado: retira 2, L05 y
        // L02)
        // Paso 18: existencias de Acetaminofén 500 mg (esperado: 180)
        // Paso 19: consultar, confirmar y anular con la cola vacía (deben mostrar
        // error)

        // ================== PERSONA 2 ==================
        // Paso 4: reporte FEFO (esperado: L05, L02, L03, L01, L04)
        // Paso 5: inventario alfabético (esperado: L01, L03, L02, L04, L05)
        // Paso 6: lotes con mayor existencia (esperado: L01, L05, L02, L03, L04)
        // Paso 13: confirmar despacho (D-001 al historial, al frente D-002, 2 en cola)
        // Paso 15: confirmar despacho (D-003 al historial, cola vacía)
        // Paso 16: reporte de despachos confirmados (esperado: D-003, D-001)
        // Paso 20: ordenar una lista vacía (debe mostrar error)



        // ================== PERSONA 3 ==================
        // Paso 7: despachar 70 de Acetaminofén 500 mg a Pediatría (D-001)
        // Paso 8: despachar 30 de Amoxicilina 500 mg a UCI (D-002)
        // Paso 9: despachar 300 de Acetaminofén 500 mg a Urgencias (debe rechazarse)
        // Paso 10: despachar 20 de Losartán 50 mg a Cuidados intermedios (D-003)
        // Paso 11: despachar 10 de Losartán 50 mg a UCI con fecha 2026-12-01 (debe
        // rechazarse)
        // Paso 12: consultar el despacho a salir (esperado: D-001, 3 en cola)


    }
}
