package mx.unam.ciencias.edd.proyecto1;

import mx.unam.ciencias.edd.Lista;

/**
 * Class containing methods to sort a list of Line objects.
 */
public class Sorting {
    
     /**
     * Sorts a list of Line objects in lexicographic order.
     * @param list The list of Line objects to be sorted.
     * @return A sorted list of Line objects.
     */
    public static Lista<Line> sort(Lista<Line> l) {
	return l.mergeSort((a, b) ->
	        a.getCleanedLine().compareTo(b.getCleanedLine()));
    }

    /**
     * Sorts a list of Line objects in reverse lexicographic order.
     * @param list The list of Line objects to be sorted in reverse order.
     * @return A sorted list of Line objects in reverse order.
     */
    public static Lista<Line> sortRev(Lista<Line> l) {
        return sort(l).reversa();
    }
}
