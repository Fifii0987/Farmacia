package estructuras.cola;
import estructuras.Nodo;

public class ColaGenerica<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int tamanio;

    ColaGenerica(){
        primero = null;
        ultimo = null;
        tamanio = 0;
    }

    public boolean estaVacia(){
        return primero == null;//si esto se cumple, entonces devuelve true
    }
    
    public void insertar(T elemento){
        Nodo<T> nuevo = new Nodo<>();
        if(estaVacia()){
            primero = nuevo;
        }else{
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
        


    }
}
