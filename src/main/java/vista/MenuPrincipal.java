package vista;

import controladores.ControladorFarmacia;
import modelos.Lote;
import modelos.Despacho;
import estructuras.lista.ListaGenerica;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import modelos.Movimiento;
import modelos.comparadores.ComparadorFEFO;
import estructuras.ordenamiento.Ordenamiento;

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
                    case 13:
                        pruebaMenu();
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

    private int leerEntero(String mensaje) {// si el usuario escribe algo que no es un entero, le avisa y vuelve a
                                            // pedirlo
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

    private int leerCantidad() {// para que el usuario ingrese la cantidad de unidades a despachar, debe ser
                                // mayor que 0
        int cantidad = leerEntero("Cantidad de unidades: ");
        while (cantidad <= 0) {
            System.out.println("Error: la cantidad debe ser mayor que 0.");
            cantidad = leerEntero("Cantidad de unidades: ");
        }
        return cantidad;
    }

    private String leerServicio() {// para seleccionar uno de los servicios quemados, no se escribe el nombre, sino
                                   // que se selecciona de una lista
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
        System.out.println("13. Ejecutar pruebas de la guía");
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

    private void opcionConsultarStockBajo() { // imprimir con un ciclo en el menú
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

    private void opcionInventarioAlfabetico() { // imprimir con un ciclo en el menú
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









    //hecho con IA

    // ===================== PRUEBAS DE LA GUÍA (pasos 1 a 21) =====================
    // Usa su propio controlador con datos "quemados", así que no depende de lo que
    // se
    // haya hecho antes en el menú. Se ejecuta con la opción 13.
    public void pruebaMenu() {
        ControladorFarmacia c = new ControladorFarmacia();
        LocalDate fechaBase = LocalDate.of(2026, 11, 1); // "fecha del día" para los pasos 7 a 10

        // ---------- Paso 1 ----------
        pruebaTitulo(1, "Registrar L01 a L05 y luego otro L03", "5 lotes; el segundo L03 se rechaza");
        c.registrarLote(new Lote("L01", "Acetaminofén 500 mg", 200, LocalDate.of(2027, 3, 31)));
        c.registrarLote(new Lote("L02", "Amoxicilina 500 mg", 80, LocalDate.of(2026, 12, 15)));
        c.registrarLote(new Lote("L03", "Acetaminofén 500 mg", 50, LocalDate.of(2026, 12, 31)));
        c.registrarLote(new Lote("L04", "Ibuprofeno 400 mg", 15, LocalDate.of(2027, 6, 30)));
        c.registrarLote(new Lote("L05", "Losartán 50 mg", 120, LocalDate.of(2026, 11, 30)));
        try {
            c.registrarLote(new Lote("L03", "Acetaminofén 500 mg", 50, LocalDate.of(2026, 12, 31)));
            System.out.println("ERROR: el segundo L03 se aceptó");
        } catch (Exception e) {
            System.out.println("Segundo L03 rechazado: " + e.getMessage());
        }
        System.out.println("Lotes registrados: " + c.lotesMayorExistencia().tamanio());

        // ---------- Paso 2 ----------
        pruebaTitulo(2, "Existencias de Acetaminofén 500 mg", "250");
        int total = c.ConsultarExistencias("Acetaminofén 500 mg");
        System.out.println("Total: " + total);

        // ---------- Paso 3 ----------
        pruebaTitulo(3, "Stock bajo con n = 20", "L04");
        System.out.println(pruebaCodigos(c.consultarStockBajo(20), false));

        // ---------- Paso 4 ----------
        pruebaTitulo(4, "Reporte FEFO", "L05, L02, L03, L01, L04");
        c.generarReporteFEFO();

        // ---------- Paso 5 ----------
        pruebaTitulo(5, "Inventario alfabético", "L01, L03, L02, L04, L05");
        System.out.println(pruebaCodigos(c.consultarInventarioAlfabetico(), false));

        // ---------- Paso 6 ----------
        pruebaTitulo(6, "Lotes con mayor existencia", "L01 (200), L05 (120), L02 (80), L03 (50), L04 (15)");
        System.out.println(pruebaCodigos(c.lotesMayorExistencia(), true));

        // ---------- Paso 7 ----------
        pruebaTitulo(7, "Despachar 70 de Acetaminofén 500 mg a Pediatría",
                "D-001 con 50 de L03 y 20 de L01; L03 en 0 y L01 en 180");
        pruebaDespachar(c, "Pediatría", "Acetaminofén 500 mg", 70, fechaBase);
        System.out.println("Lotes: " + pruebaCodigos(c.lotesMayorExistencia(), true));

        // ---------- Paso 8 ----------
        pruebaTitulo(8, "Despachar 30 de Amoxicilina 500 mg a UCI", "D-002 con 30 de L02; L02 en 50");
        pruebaDespachar(c, "UCI", "Amoxicilina 500 mg", 30, fechaBase);
        System.out.println("Lotes: " + pruebaCodigos(c.lotesMayorExistencia(), true));

        // ---------- Paso 9 ----------
        pruebaTitulo(9, "Despachar 300 de Acetaminofén 500 mg a Urgencias",
                "Rechazado: solo hay 180; no cambia nada ni se asigna código");
        pruebaDespachar(c, "Urgencias", "Acetaminofén 500 mg", 300, fechaBase);
        System.out.println("Lotes: " + pruebaCodigos(c.lotesMayorExistencia(), true));

        // ---------- Paso 10 ----------
        pruebaTitulo(10, "Despachar 20 de Losartán 50 mg a Cuidados intermedios",
                "D-003 con 20 de L05; L05 en 100");
        pruebaDespachar(c, "Cuidados intermedios", "Losartán 50 mg", 20, fechaBase);
        System.out.println("Lotes: " + pruebaCodigos(c.lotesMayorExistencia(), true));

        // ---------- Paso 11 ----------
        pruebaTitulo(11, "Despachar 10 de Losartán 50 mg a UCI con fecha 2026-12-01",
                "Rechazado: L05 venció el 2026-11-30");
        pruebaDespachar(c, "UCI", "Losartán 50 mg", 10, LocalDate.of(2026, 12, 1));

        // ---------- Paso 12 ----------
        pruebaTitulo(12, "Consultar el despacho a salir", "D-001 (Pediatría) y 3 en cola");
        c.consultarDespachoAlSalir();

        // ---------- Paso 13 ----------
        pruebaTitulo(13, "Confirmar despacho", "D-001 pasa al historial; al frente D-002 y 2 en cola");
        c.confirmarDespacho();
        c.consultarDespachoAlSalir();

        // ---------- Paso 14 ----------
        pruebaTitulo(14, "Anular despacho", "D-002 se anula y L02 vuelve a 80; al frente D-003 y 1 en cola");
        c.anularDespacho();
        System.out.println("Lotes: " + pruebaCodigos(c.lotesMayorExistencia(), true));
        c.consultarDespachoAlSalir();

        // ---------- Paso 15 ----------
        pruebaTitulo(15, "Confirmar despacho", "D-003 pasa al historial; la cola queda vacía");
        c.confirmarDespacho();
        System.out.println("Despachos en cola: " + c.contarDespachosPendientes());

        // ---------- Paso 16 ----------
        pruebaTitulo(16, "Reporte de despachos confirmados",
                "D-003 (Cuidados intermedios), D-001 (Pediatría)");
        c.mostrarReporteDespachosConfirmados();

        // ---------- Paso 17 ----------
        pruebaTitulo(17, "Retirar vencidos con fecha de corte 2026-12-20", "Retira 2 lotes: L05 y L02");
        int retirados = c.retirarVencidos(LocalDate.of(2026, 12, 20));
        System.out.println("Se retiraron: " + retirados);
        System.out.println("Quedan: " + pruebaCodigos(c.lotesMayorExistencia(), true));

        // ---------- Paso 18 ----------
        pruebaTitulo(18, "Existencias de Acetaminofén 500 mg", "180");
        System.out.println("Total: " + c.ConsultarExistencias("Acetaminofén 500 mg"));

        // ---------- Paso 19 ----------
        pruebaTitulo(19, "Consultar, confirmar y anular con la cola vacía", "Mensaje de error en las tres");
        try {
            c.consultarDespachoAlSalir();
            System.out.println("ERROR: debió fallar al consultar");
        } catch (Exception e) {
            System.out.println("Consultar -> Error: " + e.getMessage());
        }
        try {
            c.confirmarDespacho();
            System.out.println("ERROR: debió fallar al confirmar");
        } catch (Exception e) {
            System.out.println("Confirmar -> Error: " + e.getMessage());
        }
        try {
            c.anularDespacho();
            System.out.println("ERROR: debió fallar al anular");
        } catch (Exception e) {
            System.out.println("Anular -> Error: " + e.getMessage());
        }

        // ---------- Paso 20 ----------
        pruebaTitulo(20, "Ordenar una lista vacía", "Mensaje de error");
        try {
            Ordenamiento.ordenar(new ListaGenerica<Lote>(), new ComparadorFEFO());
            System.out.println("ERROR: debió fallar al ordenar");
        } catch (Exception e) {
            System.out.println("Ordenar lista vacía -> Error: " + e.getMessage());
        }

        // ---------- Paso 21 ----------
        pruebaTitulo(21, "Explicación de las clases", "Cada integrante explica dónde se implementa cada funcionalidad");
        System.out.println("(Se explica en la sustentación, no se ejecuta nada.)");
    }

    // ---------- ayudas de las pruebas ----------

    // Imprime el encabezado de cada paso con lo que debe salir
    private void pruebaTitulo(int paso, String operacion, String esperado) {
        System.out.println();
        System.out.println("========== PASO " + paso + ": " + operacion + " ==========");
        System.out.println("Esperado: " + esperado);
    }

    // Convierte una lista de lotes en texto: "L01 (200), L05 (120)" o solo "L01,
    // L05"
    private String pruebaCodigos(ListaGenerica<Lote> lista, boolean conCantidad) {
        String texto = "";
        for (int i = 0; i < lista.tamanio(); i++) {
            Lote l = lista.obtener(i);
            if (i > 0) {
                texto += ", ";
            }
            texto += l.getCodigo();
            if (conCantidad) {
                texto += " (" + l.getCantidad() + ")";
            }
        }
        return texto;
    }

    // Arma un despacho (armarDespacho ya le asigna el código y lo encola) y muestra
    // sus movimientos.
    // Si el controlador lo rechaza, muestra el error.
    private void pruebaDespachar(ControladorFarmacia c, String servicio, String medicamento,
            int cantidad, LocalDate fecha) {
        try {
            Despacho d = c.armarDespacho(servicio, medicamento, cantidad, fecha);
            System.out.println("Armado: " + d.getCodigo() + " (" + d.getServicio() + ")");
            for (int i = 0; i < d.getMovimientos().tamanio(); i++) {
                Movimiento m = d.getMovimientos().obtener(i);
                System.out.println("   - " + m.getCantidad() + " de " + m.getLote().getCodigo());
            }
        } catch (Exception e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
    }
}
