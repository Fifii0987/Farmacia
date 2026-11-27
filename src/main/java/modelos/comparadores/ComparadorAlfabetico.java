package modelos.comparadores;

import java.util.Comparator;
import modelos.Lote;

/*de la guia: Consultar inventario por Medicamento, si hay empate, por codigo. 


FUNCIONALIDAD: REPORTE inventario, 
COMPARA: LOTE, 
ORDEN: Medicamento:  
SI HAY EMPATE: POR CODIGO
*/

public class ComparadorAlfabetico implements Comparator<Lote> {
    // no necesita atributos, solo trabaja con parametos que le mandan

    @Override // como compare es de la interfaz comparator, lo reescribo para mi comparador
    public int compare(Lote lote1, Lote lote2) {

  
        int resultado = lote1.getMedicamento().compareTo(lote2.getMedicamento());

        if (resultado==0){
            String codigoLote1=lote1.getCodigo();
            String codigoLote2=lote2.getCodigo();
            return codigoLote1.compareTo(codigoLote2);
        }
        return resultado;
        
  
    }

}