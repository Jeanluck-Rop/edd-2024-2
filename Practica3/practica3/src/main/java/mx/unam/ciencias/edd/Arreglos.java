package mx.unam.ciencias.edd;

import java.util.Comparator;

/**
 * Clase para ordenar y buscar arreglos genéricos.
 */
public class Arreglos {

    /* Constructor privado para evitar instanciación. */
    private Arreglos() {}

    /**
     * Ordena el arreglo recibido usando QuickSort.
     * @param <T> tipo del que puede ser el arreglo.
     * @param arreglo el arreglo a ordenar.
     * @param comparador el comparador para ordenar el arreglo.
     */
    public static <T> void 
    quickSort(T[] arreglo, Comparator<T> comparador) {
        // Aquí va su código.
	quickSort(arreglo, 0, arreglo.length - 1, comparador);
	
    }

    /**
     * Ordena el arreglo recibido usando QuickSort.
     * @param <T> tipo del que puede ser el arreglo.
     * @param arreglo un arreglo cuyos elementos son comparables.
     */
    public static <T extends Comparable<T>> void
    quickSort(T[] arreglo) {
        quickSort(arreglo, (a, b) -> a.compareTo(b));
    }

    /**
    **/
    private static <T> void
    quickSort (T[] arreglo, int iz , int der, Comparator <T> comparador){
	if (iz < der){
	    T pivote = arreglo[der];
	    int i = iz - 1;
	    for (int j = iz; j < der; j++){
		if (comparador.compare(arreglo[j], pivote) <= 0){
		    i++;
		    intercambia(arreglo, i, j);
		}
	    }
	    intercambia(arreglo, i + 1, der);
	    int indiceP = i + 1;
	    quickSort(arreglo, iz, indiceP - 1, comparador);
	    quickSort(arreglo, indiceP + 1 , der, comparador);
	}    
    }	

    /**
     * Ordena el arreglo recibido usando SelectionSort.
     * @param <T> tipo del que puede ser el arreglo.
     * @param arreglo el arreglo a ordenar.
     * @param comparador el comparador para ordernar el arreglo.
     */
    public static <T> void
    selectionSort(T[] arreglo, Comparator<T> comparador) {
        // Aquí va su código.
	for (int i = 0; i < arreglo.length; i++){
	    int m = i;
	    for (int  j = i + 1; j < arreglo.length; j++){
		if (comparador.compare(arreglo[j],arreglo[m]) < 0)
		    m = j;
	    }
	    intercambia(arreglo, i, m);
	}
    }

    /**
     * Ordena el arreglo recibido usando SelectionSort.
     * @param <T> tipo del que puede ser el arreglo.
     * @param arreglo un arreglo cuyos elementos son comparables.
     */
    public static <T extends Comparable<T>> void
    selectionSort(T[] arreglo) {
        selectionSort(arreglo, (a, b) -> a.compareTo(b));
    }

    /**
     * Hace una búsqueda binaria del elemento en el arreglo. Regresa el índice
     * del elemento en el arreglo, o -1 si no se encuentra.
     * @param <T> tipo del que puede ser el arreglo.
     * @param arreglo el arreglo dónde buscar.
     * @param elemento el elemento a buscar.
     * @param comparador el comparador para hacer la búsqueda.
     * @return el índice del elemento en el arreglo, o -1 si no se encuentra.
     */
    public static <T> int
    busquedaBinaria(T[] arreglo, T elemento, Comparator<T> comparador) {
        // Aquí va su código.
	int izq = 0;
	int der = arreglo.length - 1;

	while (izq <= der ){
	    int m = izq + (der - izq) / 2;
	    int comparacion = comparador.compare(arreglo[m], elemento);

	    if(comparacion == 0){
		return m;
	    }

	    if (comparacion > 0){
		der = m - 1;
	    } else {
		izq = m + 1;
	    }   
	}
	return -1;
    }

    /**
     * Hace una búsqueda binaria del elemento en el arreglo. Regresa el índice
     * del elemento en el arreglo, o -1 si no se encuentra.
     * @param <T> tipo del que puede ser el arreglo.
     * @param arreglo un arreglo cuyos elementos son comparables.
     * @param elemento el elemento a buscar.
     * @return el índice del elemento en el arreglo, o -1 si no se encuentra.
     */
    public static <T extends Comparable<T>> int
    busquedaBinaria(T[] arreglo, T elemento) {
        return busquedaBinaria(arreglo, elemento, (a, b) -> a.compareTo(b));
    }

    private static <T>  void
    intercambia(T[] arreglo, int i, int j ){
	if (arreglo == null){
	    
	}
	T t = arreglo[i];
	arreglo[i]= arreglo[j];
	arreglo[j]= t;
    }
    
}
