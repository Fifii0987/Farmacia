package estructuras.ordenamiento;
/*
idea; metodo de ordenamiento es generico, sirve para lotes y despachos, entonces no sabe como comparar
dos elementos. los comparadores  compare(a,b)  retornan un numero negativo 0, o positivo dependiendo de 
la implementacion y de lo que le mande, con compare, ordenar solo se encarga de mover los elementos. solo
cambiara el comparator
 */
 
 import java.util.Comparator;
 import estructuras.lista.ListaGenerica;

public class Ordenamiento {
    private static <T> ListaGenerica<T> mergeSort(ListaGenerica<T> lista, Comparator<T> criterio) {
        //caso base: una lista de 0 o 1 elemento ya está ordenada
        if (lista.tamanio() <= 1) {
            return lista;
        }

        //dividir la lista en dos mitades
        int mitad = lista.tamanio() / 2;
        ListaGenerica<T> izquierda = new ListaGenerica<>();
        ListaGenerica<T> derecha = new ListaGenerica<>();

        for (int i = 0; i < mitad; i++) {
            izquierda.insertarAlFinal(lista.obtener(i));
        }
        for (int i = mitad; i < lista.tamanio(); i++) {
            derecha.insertarAlFinal(lista.obtener(i));
        }

        //llamadas recursivas para ordenar cada mitad
        izquierda = mergeSort(izquierda, criterio);
        derecha = mergeSort(derecha, criterio);

        //mezclamos ambas mitades ya ordenadas
        return mezclar(izquierda, derecha, criterio);
    }

    private static <T> ListaGenerica<T> mezclar(ListaGenerica<T> izq, ListaGenerica<T> der, Comparator<T> criterio) {
        ListaGenerica<T> resultado = new ListaGenerica<>();
        int i = 0; //indice para recorrer 'izq'
        int j = 0; //indice para recorrer 'der'

        //comparamos los elementos de ambas listas y agregamos el menor primero
        while (i < izq.tamanio() && j < der.tamanio()) {
            T elemIzq = izq.obtener(i);
            T elemDer = der.obtener(j);

            if (criterio.compare(elemIzq, elemDer) <= 0) {
                resultado.insertarAlFinal(elemIzq);
                i++;
            } else {
                resultado.insertarAlFinal(elemDer);
                j++;
            }
        }

        //si quedaron elementos sobrantes en la mitad izquierda, los agregamos todos
        while (i < izq.tamanio()) {
            resultado.insertarAlFinal(izq.obtener(i));
            i++;
        }

        //si quedaron elementos sobrantes en la mitad derecha, los agregamos todos
        while (j < der.tamanio()) {
            resultado.insertarAlFinal(der.obtener(j));
            j++;
        }

        return resultado;
    }

    public static <T> void ordenar(ListaGenerica<T> lista, Comparator<T> criterio){
        if(lista == null || lista.estaVacia()){
            throw new IllegalStateException("Error: No se puede ordenar una lista vacía.");
        }
        if(lista.tamanio() <= 1){
            return;
        }
        //obtenemos una nueva lista ya ordenada
        ListaGenerica<T> listaOrdenada = mergeSort(lista, criterio);

        //vaciamos la lista original y le pasamos los elementos ordenados
        // (como el método es void, debemos modificar la lista que entró por parámetro)
        while (!lista.estaVacia()) {
            lista.eliminar(0);
        }
        for (int i = 0; i < listaOrdenada.tamanio(); i++) {
            lista.insertarAlFinal(listaOrdenada.obtener(i));
        }
    }
}
