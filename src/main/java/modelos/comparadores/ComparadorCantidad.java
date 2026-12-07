package modelos.comparadores;

import java.util.Comparator;
import modelos.Lote;

/*de la guia: . Lotes por cantidad descendente; si hay empate, por
código.


FUNCIONALIDAD: REPORTE cantidad, 
COMPARA: LOTE, 
ORDEN: cantidad:  
SI HAY EMPATE: POR CODIGO
*/

public class ComparadorCantidad implements Comparator<Lote> {

    @Override
    public int compare(Lote lote1, Lote lote2) {
        // en la comparacion va primero lote2 y despues lote1 por el orden decendente eso solo es
        //en la comparacion de cantidades van de mayor a menor, si fuera ascendente seria lote1 y lote2
        int resultado = Integer.compare(lote2.getCantidad(), lote1.getCantidad());

        if (resultado==0){
            String codigoLote1=lote1.getCodigo();
            String codigoLote2=lote2.getCodigo();
            return codigoLote1.compareTo(codigoLote2);
        }
        return resultado;
        
  
    }

}