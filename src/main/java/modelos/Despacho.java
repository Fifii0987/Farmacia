package modelos;

import estructuras.lista.ListaGenerica;

public class Despacho {
    private String codigo;
    private String servicio;
    private String medicamento;
    private ListaGenerica<Movimiento> movimientos;
    private boolean confirmado;

    public Despacho(String servicio, String medicamento) {
        this.codigo = " ";
        this.servicio = servicio;
        this.medicamento = medicamento;
        this.movimientos = new ListaGenerica<>(); // vacía para poder usarla
        this.confirmado = false;
    }

    // ===== Métodos del diagrama =====

    public void confirmar() {
        this.confirmado = true;
    }

    public boolean estaConfirmado() {
        return confirmado;
    }

    // ===== Movimientos =====

    public void agregarMovimiento(Movimiento movimiento) {
        if (movimiento == null) {
            throw new IllegalArgumentException("El movimiento no puede ser nulo");
        }
        if (confirmado) {
            throw new IllegalStateException("No se pueden agregar movimientos a un despacho confirmado");
        }
        movimientos.insertarAlFinal(movimiento);
    }

    // ===== Getters =====

    public String getCodigo() {
        return codigo;
    }

    public String getServicio() {
        return servicio;
    }

    public String getMedicamento() {
        return medicamento;
    }

    public ListaGenerica<Movimiento> getMovimientos() {
        return movimientos;
    }

    @Override
    public String toString() {
        return "Despacho{" +
                "codigo='" + codigo + '\'' +
                ", servicio='" + servicio + '\'' +
                ", medicamento='" + medicamento + '\'' +
                ", confirmado=" + confirmado +
                '}';
    }

    //setters
    public void setCodigo(String codigo) {
        this.codigo=codigo;
    }
}