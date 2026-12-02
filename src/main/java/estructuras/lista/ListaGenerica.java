package estructuras.lista;

/*
Los lotes (en ControladorFarmacia): ListaGenerica<Lote>. Es la más usada. La necesitan registrar lote, existencias, 
stock bajo, retirar vencidos, los tres reportes de ordenamiento, y armar y anular despachos.

Los movimientos (dentro de Despacho): ListaGenerica<Movimiento>. Guarda de qué lotes salieron las unidades.

El historial (en ControladorFarmacia): ListaGenerica<Despacho>. Guarda los despachos confirmados, que luego se 
ordenan para el reporte de la funcionalidad 13.

*/

public class ListaGenerica<T> {// guarda lotes o despachos( despachos en un historial)
    private Nodo<T> head;
    private Nodo<T> end;
    private int size;

    public ListaGenerica() {
        this.head = null;
        this.end = null;
        this.size = 0;
    }

    public boolean estaVacia() {// ojo: diferencia estaVacia y ValidarNoVacia
        return head == null;
    }

    public int tamanio() {
        return size;
    }

    private void validarNoVacia() {
        if (estaVacia()) {
            throw new IllegalStateException("La lista está vacía");
        }
    }

    // el índice debe estar entre 0 y size - 1
    private void validarIndice(int indice) {
        if (indice < 0 || indice >= size) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
    }

    // recorre desde head hasta el índice y devuelve ese nodo (uso interno)
    private Nodo<T> obtenerNodo(int indice) {
        validarIndice(indice);
        Nodo<T> actual = head;
        for (int i = 0; i < indice; i++) {
            actual = actual.getSiguiente();
        }
        return actual;
    }

    // agregar
    public void insertarAlFinal(T dato) {
        Nodo<T> nuevo = new Nodo<T>(dato);
        if (estaVacia()) {
            head = nuevo;
            end = nuevo;
        } else {
            end.setSiguiente(nuevo);
            nuevo.setSiguiente(null);
            end = nuevo;
        }
        size++;
    }

    // eliminar
    public void eliminar(int indice) {// eliminar por indice
        validarNoVacia();
        validarIndice(indice);
        if (indice == 0) {
            // se elimina el primero: head avanza
            head = head.getSiguiente();
            if (head == null) {
                // era el único elemento: la lista queda vacía
                end = null;
            }
        } else {
            // medio o final: el anterior se salta al nodo eliminado
            Nodo<T> anterior = obtenerNodo(indice - 1); // anterior al nodo de mi indice
            Nodo<T> eliminado = anterior.getSiguiente();
            anterior.setSiguiente(eliminado.getSiguiente());
            if (eliminado == end) {
                // se eliminó el último: end retrocede
                end = anterior;
            }
        }
        size--;
    }

    // obtener
    /*
     * si por ejepmplo quiero obtener en controladorfarmacia la cantidad de
     * medicamentos de un lote, primero llamamoa obtener
     * para tener el objeto y despues lote.getcantidad()
     */
    public T obtener(int indice) {// devuelve el dato (T) de esa posición, no el nodo, devuevle objeto despahc o
                                  // lote
        return obtenerNodo(indice).getDato();
    }

    // remplazar
    public void reemplazar(int indice, T dato) {// cambia el dato de esa posición (lo usa el ordenamiento)
        obtenerNodo(indice).setDato(dato);
    }

    // retornar copia(para los reportes generados)
    public ListaGenerica<T> copiar() {// nodos nuevos, pero los mismos objetos (no copia los Lote) PARA LOS REPORTES
                                      // ORDENADOS
        ListaGenerica<T> copia = new ListaGenerica<>();
        Nodo<T> actual = head;
        while (actual != null) {
            copia.insertarAlFinal(actual.getDato());
            actual = actual.getSiguiente();
        }
        return copia;
    }

    public void imprimirLista() {

        validarNoVacia();
        Nodo<T> lector = head;

        while (lector != null) {
            
            System.out.println(lector.getDato());
            lector = lector.getSiguiente();

        }
    }

}