package mx.unam.ciencias.edd;

import java.util.Comparator;

/**
 * Clase para ordenar y buscar arreglos genéricos.
 */
public class Arreglos {

    /* Constructor privado para evitar instanciación. */
    private Arreglos() {}

    /**
     * Ordena el arreglo recibido usando QickSort.
     * @param <T> tipo del que puede ser el arreglo.
     * @param arreglo el arreglo a ordenar.
     * @param comparador el comparador para ordenar el arreglo.
     */
    public static <T> void
    quickSort(T[] arreglo, Comparator<T> comparador) {
        // Aquí va su código.
	quickSort(arreglo, comparador, 0, arreglo.length-1);
    }

    /**
     * Ordena el arreglo recibido usando QickSort.
     * @param <T> tipo del que puede ser el arreglo.
     * @param arreglo un arreglo cuyos elementos son comparables.
     */
    public static <T extends Comparable<T>> void
    quickSort(T[] arreglo) {
        quickSort(arreglo, (a, b) -> a.compareTo(b));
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
	for(int i = 0; i < arreglo.length; i++) {
	    int m = i;	    
	    for(int j = i + 1; j < arreglo.length; j++)
		if (comparador.compare(arreglo[j], arreglo[m]) < 0)
		    m = j;
	    swap(arreglo, i, m);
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
	int a = 0;
	int b = arreglo.length - 1;
	while(a <= b) {
	    int m = (a + b)/2;
	    if(comparador.compare(elemento, arreglo[m]) == 0)
		return m;
	    else if (comparador.compare(elemento, arreglo[m]) < 0)
		b = m - 1;
	    else 
		a = m + 1;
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
    
    /**
     *
     */
    private static <T> void swap(T[] a, int i, int j) {
	if (a == null)
            throw new IllegalArgumentException("No es posible el cambio.");
	
        T t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    /**
     *
     */
    private  static <T> void
	quickSort(T[] arr, Comparator<T> c, int a, int b) {
	if (b <= a)
	    return;
	int i = a + 1;
	int j = b;
	while(i < j) {
	    if(c.compare(arr[i], arr[a]) > 0 &&
	       c.compare(arr[a], arr[j]) >= 0) {
		swap(arr, i, j);
		i = i + 1;
		j = j - 1;
	    } else if(c.compare(arr[i], arr[a]) <= 0)
		i = i + 1;
	    else 
		j = j - 1;
	}
	if (c.compare(arr[i], arr[a]) > 0)
	    i = i - 1;
	swap(arr, a, i);
	quickSort(arr, c, a, i - 1);
	quickSort(arr, c, i + 1, b);
    }
}
