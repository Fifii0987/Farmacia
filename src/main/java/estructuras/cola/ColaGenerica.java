package estructuras.cola;
import estructuras.lista.Nodo;

public class ColaGenerica<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int tamanio;

    public ColaGenerica(){
        primero = null;
        ultimo = null;
        tamanio = 0;
    }

    public boolean estaVacia(){
        return primero == null;//si esto se cumple, entonces devuelve true
    }
    
    public void insertar(T elemento){
        Nodo<T> nuevo = new Nodo<>(elemento);//se pasa el elemento
        if(estaVacia()){
            primero = nuevo;
        }else{
            ultimo.setSiguiente(nuevo);//usando el setter de Nodo
        }
        ultimo = nuevo;
        tamanio++;
    }

    public T eliminar(){//ya no es void porq necesitaremos retornar ese eliminado para guardarlo en historial
        if(estaVacia()){
            throw new IllegalStateException("Error: No se puede eliminar, la cola está vacía.");
        }
        T datoEliminado = primero.getDato(); //guardo el elemento a eliminar
        primero = primero.getSiguiente();    //el segundo elemento pasa a ser el nuevo primero
        tamanio--;                           //resto 1 al contador
        
        //si la cola tenía un solo elemento, al eliminarlo 'primero' queda en null.
        //también debemos dejar 'ultimo' en null para que no quede apuntando a basura.
        if (estaVacia()) {
            ultimo = null;
        }
    
        return datoEliminado;
    }

    public T verFrente(){
        if (estaVacia()) {
            throw new IllegalStateException("Error: La cola está vacía.");
        }
        return primero.getDato();
    } 

    public int tamanio() {
        return tamanio;
    }
}
