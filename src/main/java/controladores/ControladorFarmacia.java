
package controladores;

import estructuras.lista.ListaGenerica;
import estructuras.ordenamiento.Ordenamiento;
import modelos.Despacho;
import estructuras.cola.ColaGenerica;
import modelos.Lote;
import modelos.Movimiento;
import modelos.comparadores.ComparadorServicio;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import modelos.comparadores.ComparadorFEFO;
import modelos.comparadores.ComparadorCantidad;
import modelos.comparadores.ComparadorAlfabetico;

public class ControladorFarmacia {
    //estas son las originlaes, para los reportes se utiliza una copia
    private ListaGenerica<Despacho> historial;
    private ListaGenerica<Lote> lotes;
    private ColaGenerica<Despacho> pendientes;
    private int siguienteConsecutivo;//para dar los codigos de los despachos (D-001, D-002, D-003...)

    public ControladorFarmacia() {// constructor por defecto;
        this.historial = new ListaGenerica<>();
        this.lotes = new ListaGenerica<>();
        this.pendientes = new ColaGenerica<>();
        this.siguienteConsecutivo = 1;// para que el primer despacho sea "D-001"
    }

    public ControladorFarmacia(ListaGenerica<Despacho> historial, ListaGenerica<Lote> lotes,
            ColaGenerica<Despacho> pendientes, int siguienteConsecutivo) {
        // validar historial
        if (historial != null) {//
            this.historial = historial;// si me pasan una lista valida, la uso
        } else {
            this.historial = new ListaGenerica<>();// si me pasaron null, entonces creo una vacía
        }
        this.lotes = (lotes != null) ? lotes : new ListaGenerica<>();// es lo mismo de la linea 22-26, se usa el operador ternario para acortar el codigo
        this.pendientes = (pendientes != null) ? pendientes : new ColaGenerica<>();
        if (siguienteConsecutivo > 0) {
            this.siguienteConsecutivo = siguienteConsecutivo;// si es 1 o mayor, pasa
        } else {
            this.siguienteConsecutivo = 1;// si es 0 o negativo, lo corrijo a 1
        }
    }

    // inicio metodos David Santiago (PERSONA 2 )

    public void generarReporteFEFO(){

        if (lotes == null || lotes.tamanio() == 0) {
            throw new IllegalStateException("No se puede generar el reporte porque no existen lotes registrados.");
        }

        ListaGenerica<Lote> copia = lotes.copiar();
        Ordenamiento.ordenar(copia, new ComparadorFEFO());

        LocalDate hoy = LocalDate.now();

        System.out.println("========================================");
        System.out.println("   REPORTE FEFO - Primero en vencer, primero en salir");
        System.out.println("   Fecha del reporte: " + hoy);
        System.out.println("========================================");
        System.out.println("Hay " + copia.tamanio() + " lote(s) registrado(s).");

        // Primer lote de la lista (el que vence primero)
        Lote primero = copia.obtener(0);
        long diasPrimero = ChronoUnit.DAYS.between(hoy, primero.getFechaVencimiento());

        System.out.println();
        System.out.println("El lote que se vence primero es el " + primero.getCodigo()
                + " de " + primero.getMedicamento() + ", " + describirVencimiento(diasPrimero)
                + " (" + primero.getFechaVencimiento() + ").");
        System.out.println("Quedan " + primero.getCantidad() + " unidades en ese lote.");
        System.out.println();
        System.out.println("Orden en que deben salir los lotes:");
        System.out.println("----------------------------------------");

        for (int i = 0; i < copia.tamanio(); i++) {
            Lote l = copia.obtener(i);
            long dias = ChronoUnit.DAYS.between(hoy, l.getFechaVencimiento());

            System.out.println((i + 1) + ". Lote " + l.getCodigo() + " - " + l.getMedicamento());
            System.out.println("   Unidades disponibles: " + l.getCantidad());
            System.out.println("   Fecha de vencimiento: " + l.getFechaVencimiento()
                    + " (" + describirVencimiento(dias) + ")");

            if (dias < 0) {
                System.out.println("   ATENCION: este lote ya esta vencido, no debe despacharse.");
            } else if (dias <= 30) {
                System.out.println("   Aviso: vence pronto, conviene despacharlo cuanto antes.");
            }
            System.out.println();
        }
    }

    /*
     * ESTO LO AÑADI PARA TENERM MAYOR DESCRICION CUANDO SE QUIERA REALIZAR EL
     * REPORTE , SI GUSTAN LO CAMBIAN
     */
    private static String describirVencimiento(long dias) {
        if (dias < 0) {
            long pasados = Math.abs(dias);// 
            return pasados == 1 ? "vencio ayer" : "vencio hace " + pasados + " dias";
        } else if (dias == 0) {
            return "vence hoy";
        } else if (dias == 1) {
            return "vence manana";
        } else if (dias < 30) {
            return "vence en " + dias + " dias";
        } else {
            long meses = dias / 30;
            return "vence en aproximadamente " + meses + (meses == 1 ? " mes" : " meses");
        }
    }

    public int ConsultarExistencias(String medicamento) {

        if (lotes == null || lotes.tamanio() == 0) {
            throw new IllegalStateException("Error , no existe ningun lote de medicamentos a consultar ");
        }

        int totalUnidades = 0;
        boolean encontrado = false;

        for (int i = 0; i < lotes.tamanio(); i++) {
            Lote loteActual = lotes.obtener(i);
            if (loteActual.getMedicamento().equalsIgnoreCase(medicamento.trim())) {
                encontrado = true;
                totalUnidades += loteActual.getCantidad();
                System.out.println("- Lote: " + loteActual.getCodigo()
                        + " | Cantidad: " + loteActual.getCantidad()
                        + " | Vence: " + loteActual.getFechaVencimiento());
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron lotes para el medicamento: " + medicamento);
        } else {
            System.out.println("Total de unidades disponibles: " + totalUnidades);
        }

        return totalUnidades;
    }

    /*
     * Muchachos , si preguntan porque el "l.getMedicamento()", "l,getcodigo" ect ..
     * es necesario porque la lista lotes guarda objeto
     * s de tipo Lote mezclados (por ejemplo: unos lotes son de Acetaminofén, otros
     * de Ibuprofeno, otros de Amoxicilina, etc.),
     * y ese método te permite leer de qué medicamento es cada lote
     */

    public ListaGenerica<Lote> consultarInventarioAlfabetico() {
        if (lotes == null || lotes.tamanio() == 0) {
            throw new IllegalStateException("La lista de lotes se encuentra vacia");
        }
        ListaGenerica<Lote> lotesCopia = lotes.copiar();
        Ordenamiento.ordenar(lotesCopia, new ComparadorAlfabetico());

        return lotesCopia;
    }

    public int contarDespachosPendientes() {
        if (pendientes == null) {
            return 0;
        }
        return pendientes.tamanio();
    }

    public Despacho armarDespacho(String servicio, String medicamento, int cantidadSolicitada, LocalDate fechaDespacho) {

        // 1. Validaciones
        if (servicio == null) {
            throw new IllegalArgumentException("El servicio solicitante es obligatorio.");
        }
        if (medicamento == null) {
            throw new IllegalArgumentException("El medicamento es obligatorio.");
        }
        if (cantidadSolicitada <= 0) {
            throw new IllegalArgumentException("La cantidad solicitada debe ser mayor que cero.");
        }
        if (lotes == null) {
            throw new IllegalStateException("No hay lotes disponibles en el inventario.");
        }
        if(fechaDespacho == null){
            throw new IllegalStateException("La fecha del despacho es obligatoria.");
        }

        String servicioLimpio = servicio.trim();
        String med = medicamento.trim();// trim() elimina los espacios en blanco al inicio y al final de un texto. Lo
                                        // uso por dos razones:

        // 2. Copia ordenada bajo criterio FEFO (primero en vencer, primero en salir)
        ListaGenerica<Lote> lotesOrdenados = lotes.copiar();
        Ordenamiento.ordenar(lotesOrdenados, new ComparadorFEFO());

        // 3. Verificar stock vigente suficiente ANTES de descontar
        int disponibleNoVencido = 0;
        for (int i = 0; i < lotesOrdenados.tamanio(); i++) {//recorre los lotes verifica si hay stok de ese med
            Lote l = lotesOrdenados.obtener(i);
            if (loteDisponible(l, med, fechaDespacho)) {
                disponibleNoVencido += l.getCantidad();
            }
        }
        // si no hay suficiente stock vigente para todo, lanza excepción y no hace nada
        if (disponibleNoVencido < cantidadSolicitada) {
            throw new IllegalStateException("Stock insuficiente para '" + med
                    + "'. Solicitado: " + cantidadSolicitada
                    + ", Disponible vigente: " + disponibleNoVencido);
        }

        // 4. Crear el despacho y descontar lote por lote en orden FEFO
        Despacho nuevoDespacho = new Despacho(servicioLimpio, med); // corregido: 2 parámetros
        int restante = cantidadSolicitada;

        for (int i = 0; i < lotesOrdenados.tamanio() && restante > 0; i++) {
            Lote loteActual = lotesOrdenados.obtener(i);

            if (loteDisponible(loteActual, med, fechaDespacho)) {
                int aTomar = Math.min(loteActual.getCantidad(), restante);//math.min() devuelve el menor de los dos valores, en este caso la cantidad que se puede tomar del lote actual

                loteActual.descontarUnidades(aTomar);
                nuevoDespacho.agregarMovimiento(new Movimiento(loteActual, aTomar)); // corregido: usa el método de
                                                                                     // Despacho

                restante -= aTomar; // cuántas unidades sacaste de este lote en esta vuelta del ciclo
            }
        }

        // 5. Asignar código consecutivo (D-001, D-002...) y encolar en pendientes
        registrarDespacho(nuevoDespacho);

        return nuevoDespacho;
    }

    // Un lote sirve si es del medicamento pedido, tiene unidades y no está vencido
    private boolean loteDisponible(Lote l, String medicamento, LocalDate hoy) {
        return l.getMedicamento().equalsIgnoreCase(medicamento)
                && l.getCantidad() > 0
                && !l.getFechaVencimiento().isBefore(hoy);
    }

    // fin de parte de David santiago

    // inicio metodos juan chicangana(persona 3)

    public void registrarDespacho(Despacho despachoARegistrar) {//recibo despacho y le asigno un codigo consecutivo y lo encolo en pendientes

        String codigo = String.format("D-%03d", siguienteConsecutivo);// una forma de generar el código consecutivo con ceros a la izquierda
        despachoARegistrar.setCodigo(codigo);
        this.siguienteConsecutivo++;
        pendientes.insertar(despachoARegistrar);
    }

    public void consultarDespachoAlSalir() {//muestra el despacho que está al frente de la cola de pendientes, sin eliminarlo
        Despacho despacho = pendientes.verFrente();
        System.out.println(despacho.toString());
        System.out.println("La cantidad de despachos en espera es:" + pendientes.tamanio());
    }

    public void confirmarDespacho() {
        Despacho confirmado = pendientes.eliminar();
        confirmado.confirmar();
        historial.insertarAlFinal(confirmado);
    }

    public void anularDespacho() {

        Despacho eliminado = pendientes.eliminar(); // lo tomo para devolver los medicamentos a los lotes

        ListaGenerica<Movimiento> movimientos = eliminado.getMovimientos();

        for (int i = 0; i < movimientos.tamanio(); i++) {
            Movimiento movimientoActual = movimientos.obtener(i);
            movimientoActual.getLote().devolverUnidades(movimientoActual.getCantidad());
        }

    }

    public void mostrarReporteDespachosConfirmados() {

        ListaGenerica<Despacho> copia = historial.copiar();

        Ordenamiento.ordenar(copia, new ComparadorServicio());
        copia.imprimirLista();

    }

    public ListaGenerica<String> obtenerMedicamentos() {// devuelve la lista de los medicamentos para mostrar en el menu 
        ListaGenerica<String> nombres = new ListaGenerica<>();

        for (int i = 0; i < lotes.tamanio(); i++) {// este for recrorre la lista de lotes
            String nombre = lotes.obtener(i).getMedicamento();

            boolean repetido = false;
            for (int j = 0; j < nombres.tamanio(); j++) {// este forr recorre la lista de nombres para ver si ya existe el medicamento que estoy revisando
                if (nombres.obtener(j).equals(nombre)) {
                    repetido = true;
                }
            }

            if (!repetido) {// si no está repetido, lo agrego a la lista de nombres
                nombres.insertarAlFinal(nombre);
            }
        }
        return nombres;
    }

    // final juan chicangana

    // metodos persona 1

    public ListaGenerica<Lote> consultarStockBajo(int n) {

        if (n <= 0) {
            throw new IllegalArgumentException("El valor límite debe ser mayor a 0");// atrapar en menu y revisar si
                                                                                     // resultado.estaVacia() antes de
                                                                                     // llamar a
                                                                                     // resultado.imprimirLista()
        }

        ListaGenerica<Lote> resultado = new ListaGenerica<>();// creo una lista vacía para ir agregando los lotes que cumplan la condición de stock bajo

        for (int i = 0; i < lotes.tamanio(); i++) {
            Lote loteActual = lotes.obtener(i);
            if (loteActual.getCantidad() < n) {
                resultado.insertarAlFinal(loteActual);
            }
        }
        return resultado;
    }

    // se agrega un lote a la lista mientras su codigo no se repita

    public void registrarLote(Lote lote) {

        if (lote == null) {
            throw new IllegalArgumentException("el lote ingresado no contiene informacion");
        }
        for (int i = 0; i < lotes.tamanio(); i++) {
            Lote loteActual = lotes.obtener(i);
            if (loteActual.getCodigo().equalsIgnoreCase(lote.getCodigo())) {// equalIgnoreCase ignora mayusculas o
                                                                            // minusculas
                throw new IllegalArgumentException("ya existe un lote con este codigo: " + lote.getCodigo());
            }
        }
        lotes.insertarAlFinal(lote);
    }

    public ListaGenerica<Lote> lotesMayorExistencia() {

        if (lotes == null || lotes.tamanio() == 0) {
            throw new IllegalStateException("La lista de lotes se encuentra vacia");
        }
        ListaGenerica<Lote> lotesCopia = lotes.copiar();
        Ordenamiento.ordenar(lotesCopia, new ComparadorCantidad());

        return lotesCopia;
    }

    // Dada una fecha de corte, elimina de la lista los lotes cuya fecha de
    // vencimiento es estrictamente
    // anterior a esa fecha y retorna cuántos retiró. Se debe eliminar mientras se
    // recorre la lista sin saltarse elementos

    public int retirarVencidos(LocalDate fechaCorte) {//retorna la cantidad de lotes retirados, y elimina los vencidos de la lista de lotes

        if (fechaCorte == null) {
            throw new IllegalArgumentException("fecha inválida");
        }
        int i = 0; // me sirve para recorrer la lista de lotes, y solo se incrementa si no se elimina un lote, para no saltarse elementos
        int retirados = 0;
        while (i < lotes.tamanio()) {
            Lote loteActual = lotes.obtener(i);
            if (loteActual.getFechaVencimiento().isBefore(fechaCorte)) {
                lotes.eliminar(i);
                retirados++;
            } else {
                i++; // solo avanzamos cuando el lote NO se eliminó
            }
        }
        return retirados;
    }
}
