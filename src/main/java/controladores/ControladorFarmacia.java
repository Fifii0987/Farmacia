package controladores;

import estructuras.lista.ListaGenerica;
import estructuras.ordenamiento.Ordenamiento;
import modelos.Despacho;
import estructuras.cola.ColaGenerica;
import modelos.Lote;
import modelos.Movimiento;
import modelos.comparadores.ComparadorServicio;

public class ControladorFarmacia {
    private ListaGenerica<Despacho> historial;
    private ListaGenerica<Lote> lotes;
    private ColaGenerica<Despacho> pendientes;
    private int siguienteConsecutivo;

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
        this.lotes = (lotes != null) ? lotes : new ListaGenerica<>();// es lo mismo de la linea 22-26
        this.pendientes = (pendientes != null) ? pendientes : new ColaGenerica<>();
        if (siguienteConsecutivo > 0) {
            this.siguienteConsecutivo = siguienteConsecutivo;// si es 1 o mayor, pasa
        } else {
            this.siguienteConsecutivo = 1;// si es 0 o negativo, lo corrijo a 1
        }
    }

    // inicio metodos juan chicangana(persona 3)

    public void registrarDespacho(Despacho despachoARegistrar) {

        String codigo = String.format("D-%03d", siguienteConsecutivo);
        despachoARegistrar.setCodigo(codigo);
        this.siguienteConsecutivo++;
        pendientes.insertar(despachoARegistrar);
    }

    public void consultarDespachoAlSalir() {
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

        ListaGenerica <Despacho> copia = historial.copiar();

        Ordenamiento.ordenar(copia, new ComparadorServicio());
        copia.imprimirLista();

    }

    // final juan chicangana
}
