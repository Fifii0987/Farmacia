package modelos;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Lote {
    private String codigo;
    private String medicamento;
    private int cantidad;
    private LocalDate fechaVencimiento;

    public Lote(String co, String me, int ca, LocalDate fV) {
        codigo = co;
        medicamento = me;
        cantidad = ca;
        fechaVencimiento = fV;
    }

    public void descontarUnidades(int unidades) {
        if (unidades > 0 && unidades <= cantidad) {
            cantidad -= unidades;
        }
    }

    public void devolverUnidades(int unidades) {
        if (unidades > 0) {
            cantidad += unidades;
        }
    }

    @Override
    public String toString() {
        return "Lote{" +
                "codigo='" + codigo + '\'' +
                ", medicamento='" + medicamento + '\'' +
                ", cantidad='" + cantidad + '\'' +
                ", fecha de expiración=" + fechaVencimiento +
                '}';
    }
}
