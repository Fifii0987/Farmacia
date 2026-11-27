package modelos;

/*
Un Movimiento registra cuántas unidades salieron de UN lote para un despacho.
Un despacho puede tener varios movimientos, porque si un lote no alcanza se sigue con el siguiente (FEFO).

Ejemplo (paso 7 de la guía): despachar 70 de Acetaminofén a Pediatría genera D-001 con dos movimientos:
    Movimiento(L03, 50) y Movimiento(L01, 20)

Se guarda en: ListaGenerica<Movimiento> dentro de Despacho.
Lo crea: ControladorFarmacia, al armar el despacho.
Lo lee: ControladorFarmacia, al anular un despacho, para devolver las unidades a cada lote.
*/

public class Movimiento {
    private final Lote lote;     // referencia al lote REAL de la lista, no una copia
    private final int cantidad;  // unidades que salieron de ese lote

    public Movimiento(Lote lote, int cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad del movimiento debe ser mayor a 0");
        }
        this.lote = lote;
        this.cantidad = cantidad;
    }

    // no hay setters: un movimiento es un registro de lo que ya pasó y no debe cambiar

    public Lote getLote() {
        return lote;
    }

    public int getCantidad() {
        return cantidad;
    }

    // para mostrar el movimiento en pantalla, por ejemplo: "L03: 50 unidades"
    @Override
    public String toString() {
        return lote.getCodigo() + ": " + cantidad + " unidades";
    }
}