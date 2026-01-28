package mx.unam.ciencias.edd;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Clase para montículos mínimos (<i>min heaps</i>).
 */
public class MonticuloMinimo<T extends Comparable<T>>
    implements Coleccion<T>, MonticuloDijkstra<T> {

    /* Clase interna privada para iteradores. */
    private class Iterador implements Iterator<T> {

        /* Índice del iterador. */
        private int indice;

        /* Nos dice si hay un siguiente elemento. */
        @Override public boolean hasNext() {
            // Aquí va su código.
	    return indice < elementos;
        }

        /* Regresa el siguiente elemento. */
        @Override public T next() {
            // Aquí va su código.
	    if (indice >= elementos)
		throw new NoSuchElementException("No hay siguiente elemento.");
	    return arbol[indice++];
        }
    }

    /* El número de elementos en el arreglo. */
    private int elementos;
    /* Los índices. */
    private Diccionario<T, Integer> indices;
    /* Usamos un truco para poder utilizar arreglos genéricos. */
    private T[] arbol;

    /* Truco para crear arreglos genéricos. Es necesario hacerlo así por cómo
       Java implementa sus genéricos; de otra forma obtenemos advertencias del
       compilador. */
    @SuppressWarnings("unchecked") private T[] nuevoArreglo(int n) {
        return (T[])(new Comparable[n]);
    }

    /**
     * Constructor sin parámetros. Es más eficiente usar {@link
     * #MonticuloMinimo(Coleccion)} o {@link #MonticuloMinimo(Iterable,int)},
     * pero se ofrece este constructor por completez.
     */
    public MonticuloMinimo() {
        // Aquí va su código.
	arbol = nuevoArreglo(100);
	this.indices = new Diccionario<>();
    }

    /**
     * Constructor para montículo mínimo que recibe una colección. Es más barato
     * construir un montículo con todos sus elementos de antemano (tiempo
     * <i>O</i>(<i>n</i>)), que el insertándolos uno por uno (tiempo
     * <i>O</i>(<i>n</i> log <i>n</i>)).
     * @param coleccion la colección a partir de la cuál queremos construir el
     *                  montículo.
     */
    public MonticuloMinimo(Coleccion<T> coleccion) {
        this(coleccion, coleccion.getElementos());
    }

    /**
     * Constructor para montículo mínimo que recibe un iterable y el número de
     * elementos en el mismo. Es más barato construir un montículo con todos sus
     * elementos de antemano (tiempo <i>O</i>(<i>n</i>)), que el insertándolos
     * uno por uno (tiempo <i>O</i>(<i>n</i> log <i>n</i>)).
     * @param iterable el iterable a partir de la cuál queremos construir el
     *                 montículo.
     * @param n el número de elementos en el iterable.
     */
    public MonticuloMinimo(Iterable<T> iterable, int n) {
        // Aquí va su código.
	arbol = nuevoArreglo(n);
	indices = new Diccionario<>(n);
        for (T e : iterable)
	    if(e != null)
		agrega(e);
    }

    /**
     * Agrega un nuevo elemento en el montículo.
     * @param elemento el elemento a agregar en el montículo.
     */
    @Override public void agrega(T elemento) {
        // Aquí va su código.
	if (elementos == arbol.length) {
	    T[] arbolito = nuevoArreglo(elementos * 2);
            for (int i = 0; i < elementos; i++)
                arbolito[i] = arbol[i];
            arbol = arbolito;
	}
	elementos++;
	arbol[elementos - 1] = elemento;
        indices.agrega(elemento, elementos - 1);
	monticuleaArriba(elementos - 1);
    }

    /**
     * Elimina el elemento mínimo del montículo.
     * @return el elemento mínimo del montículo.
     * @throws IllegalStateException si el montículo es vacío.
     */
    @Override public T elimina() {
        // Aquí va su código.
	if (elementos == 0)
	    throw new IllegalStateException("El montículo está vacío.");
	T raiz = arbol[0];
	swap(0, elementos - 1);
	indices.elimina(raiz);
	elementos--;
	monticuleaAbajo(0);
	return raiz;
    }

    /**
     * Elimina un elemento del montículo.
     * @param elemento a eliminar del montículo.
     */
    @Override public void elimina(T elemento) {
        // Aquí va su código.
	int i = indices.get(elemento);
	swap(i, elementos - 1);
	indices.elimina(elemento);
	elementos--;
	reordena(arbol[i]);
    }

    /* Elimina el elemento en el índice. */
    private T eliminaElemento(int indice) {
        // Aquí va su código.
	T raiz = arbol[indice];
	swap(indice, elementos - 1);
        indices.elimina(raiz);
	elementos--;
	if (indice < elementos)
            reordena(arbol[indice]);
	return raiz;
    }

    /**
     * Nos dice si un elemento está contenido en el montículo.
     * @param elemento el elemento que queremos saber si está contenido.
     * @return <code>true</code> si el elemento está contenido,
     *         <code>false</code> en otro caso.
     */
    @Override public boolean contiene(T elemento) {
        // Aquí va su código.
        return indices.contiene(elemento);
    }

    /**
     * Nos dice si el montículo es vacío.
     * @return <code>true</code> si ya no hay elementos en el montículo,
     *         <code>false</code> en otro caso.
     */
    @Override public boolean esVacia() {
        // Aquí va su código.	
	return elementos == 0;
    }

    /**
     * Limpia el montículo de elementos, dejándolo vacío.
     */
    @Override public void limpia() {
        // Aquí va su código.
	elementos = 0;
    }

   /**
     * Reordena un elemento en el árbol.
     * @param elemento el elemento que hay que reordenar.
     */
    @Override public void reordena(T elemento) {
        // Aquí va su código.
	if(!indices.contiene(elemento))
	    return;
	int i = indices.get(elemento);
        monticuleaArriba(i);
        monticuleaAbajo(i);
    }

    /* Acomoda hacia abajo (min-heapify); ve si el nodo actual (i) es mayor que
     * alguno de sus hijos (2*i+1, 2*i+2). Si así es, reemplaza el nodo con el
     * hijo menor, y recursivamente hace lo mismo con el hijo menor (que tiene
     * el valor del que era su padre). */
    private void acomodaAbajo(int i) {
        // Aquí va su código.
	while (true) {
	    int bro = (2 * i) + 1;
	    int sis = (2 * i) + 2;
	    int ultimo = i;
	    if (bro < elementos && arbol[bro].compareTo(arbol[ultimo]) < 0)
		ultimo = bro;
	    if (sis < elementos && arbol[sis].compareTo(arbol[ultimo]) < 0)
		ultimo = sis;
	    if (ultimo == i)
		break;
            swap(i, ultimo);
	    i = ultimo;
	}
    }

    /**
     * Regresa el número de elementos en el montículo mínimo.
     * @return el número de elementos en el montículo mínimo.
     */
    @Override public int getElementos() {
        // Aquí va su código.
	return elementos;
    }

    /**
     * Regresa el <i>i</i>-ésimo elemento del árbol, por niveles.
     * @param i el índice del elemento que queremos, en <em>in-order</em>.
     * @return el <i>i</i>-ésimo elemento del árbol, por niveles.
     * @throws NoSuchElementException si i es menor que cero, o mayor o igual
     *         que el número de elementos.
     */
    @Override public T get(int i) {
        // Aquí va su código.
	if (i < 0 || i >= elementos)
	    throw new NoSuchElementException("No se encuentra el elemento.");
	return arbol[i];
    }

    /**
     * Regresa una representación en cadena del montículo mínimo.
     * @return una representación en cadena del montículo mínimo.
     */
    @Override public String toString() {
        // Aquí va su código.
	StringBuffer sb = new StringBuffer();
	for (T elemento : arbol)
	    sb.append(elemento).append(", ");
	return sb.toString();
    }

    /**
     * Nos dice si el montículo mínimo es igual al objeto recibido.
     * @param objeto el objeto con el que queremos comparar el montículo mínimo.
     * @return <code>true</code> si el objeto recibido es un montículo mínimo
     *         igual al que llama el método; <code>false</code> en otro caso.
     */
    @Override public boolean equals(Object objeto) {
        if (objeto == null || getClass() != objeto.getClass())
            return false;
        @SuppressWarnings("unchecked") MonticuloMinimo<T> monticulo =
            (MonticuloMinimo<T>)objeto;
        // Aquí va su código.
	if (elementos != monticulo.elementos)
            return false;
        for (int i = 0; i < elementos; i++)
            if (!arbol[i].equals(monticulo.arbol[i]))
                return false;
        return true;
    }

    /**
     * Regresa un iterador para iterar el montículo mínimo. El montículo se
     * itera en orden BFS.
     * @return un iterador para iterar el montículo mínimo.
     */
    @Override public Iterator<T> iterator() {
        return new Iterador();
    }

    /**
     * Ordena la colección usando HeapSort.
     * @param <T> tipo del que puede ser el arreglo.
     * @param coleccion la colección a ordenar.
     * @return una lista ordenada con los elementos de la colección.
     */
    public static <T extends Comparable<T>>
    Lista<T> heapSort(Coleccion<T> coleccion) {
        // Aquí va su código.
	Lista<T> l2 = new Lista<>();
	MonticuloMinimo<T> m = new MonticuloMinimo<>(coleccion);
	while (!m.esVacia()) {
	    T e = m.elimina();
	    l2.agrega(e);
	}
	return l2;
    }

    /**
     *
     */
    private void swap(int i, int j) {
        T t = arbol[j];
        arbol[j] = arbol[i];
	arbol[i] = t;
	indices.agrega(arbol[j], j);
	indices.agrega(arbol[i], i);
    }

    /**
     *
     */
    private void monticuleaArriba(int i) {
        int padresanto = (i - 1)/2;
        while (i > 0 && arbol[i].compareTo(arbol[padresanto]) < 0) {
            swap(i, padresanto);
	    i = padresanto;
            padresanto = (i - 1)/2;
	}
    }
    
    /**
     *
     */
    private void monticuleaAbajo(int i) {
	while (true) {
	    int bro = (2 * i) + 1;
	    int sis = (2 * i) + 2;
	    int ultimo = i;
	    if (bro < elementos && arbol[bro].compareTo(arbol[ultimo]) < 0)
		ultimo = bro;
	    if (sis < elementos && arbol[sis].compareTo(arbol[ultimo]) < 0)
		ultimo = sis;
	    if (ultimo == i)
		break;
            swap(i, ultimo);
	    i = ultimo;
	}
    }
}
