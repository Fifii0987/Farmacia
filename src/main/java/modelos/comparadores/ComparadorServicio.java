package modelos.comparadores;

import java.util.Comparator;
import modelos.Despacho;

/*de la guia: . Reporte de despachos confirmados. Muestra el historial ordenado por servicio y, si hay empate,
por código de despacho, reutilizando el mismo método de ordenamiento.

FUNCIONALIDAD: REPORTE por servicio, 
COMPARA: despaco, 
ORDEN: servicio:  
SI hAY EMPATE: POR CODIGO de despacho
*/

public class ComparadorServicio implements Comparator<Despacho> {

    @Override
    public int compare(Despacho despacho1,  Despacho despacho2) {

        // se ordena de tipo alfabetico 
        int resultado = despacho1.getServicio().compareTo(despacho2.getServicio());

        if (resultado==0){
            String codigoDespacho1=despacho1.getCodigo();
            String codigoDespacho2=despacho2.getCodigo();
            return codigoDespacho1.compareTo(codigoDespacho2);
        }
        return resultado;
        
  
    }

}