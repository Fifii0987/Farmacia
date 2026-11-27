package modelos.comparadores;

import java.util.Comparator;
import modelos.Lote;

/*de la guia: Generar reporte FEFO. Lotes del que vence primero al que vence último; si hay empate, por
código.

idea: comparador fefo retorna positivo o negativo si las fechas son diferentes, 0 si son iguales
si son iguales, segun la guia, el desempate se hara con el codigo del lote.


FUNCIONALIDAD: REPORTE FEFO, 
COMPARA: LOTE, 
ORDEN: FECHA: DEL QUE VENCE PRIMERO AL ULTIMO, 
SI HAY EMPATE: POR CODIGO
*/
//implements porque comparator es una interfaz <T> Lote porque este FEFO es solo de lote
public class ComparadorFEFO implements Comparator<Lote> {
    // no necesita atributos, solo trabaja con parametos que le mandan

    @Override // como compare es de la interfaz comparator, lo reescribo para mi FEFO
    public int compare(Lote lote1, Lote lote2) {

        //si l1 vence antes que l2, retorna negativo 
        int resultado = lote1.getFechaVencimiento().compareTo(lote2.getFechaVencimiento());

        if (resultado==0){//si fechas iguales pasa al desempate
            String codigoLote1=lote1.getCodigo();
            String codigoLote2=lote2.getCodigo();
            return codigoLote1.compareTo(codigoLote2);
        }
        return resultado;
        
  
    }

}
