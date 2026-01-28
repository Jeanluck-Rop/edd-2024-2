package mx.unam.ciencias.edd;

import java.util.Iterator;

/**
 * <p>Clase para árboles binarios ordenados. Los árboles son genéricos, pero
 * acotados a la interfaz {@link Comparable}.</p>
 *
 * <p>Un árbol instancia de esta clase siempre cumple que:</p>
 * <ul>
 *   <li>Cualquier elemento en el árbol es mayor o igual que todos sus
 *       descendientes por la izquierda.</li>
 *   <li>Cualquier elemento en el árbol es menor o igual que todos sus
 *       descendientes por la derecha.</li>
 * </ul>
 */
public class ArbolBinarioOrdenado<T extends Comparable<T>>
    extends ArbolBinario<T> {

    /* Clase interna privada para iteradores. */
    private class Iterador implements Iterator<T> {

        /* Pila para recorrer los vértices en DFS in-order. */
        private Pila<Vertice> pila;

        /* Inicializa al iterador. */
        private Iterador() {
            // Aquí va su código.
	    pila = new Pila<Vertice>();
	    if(raiz == null)
		return;
	    pila.mete(raiz);
	    Vertice v = raiz;
	    while((v = v.izquierdo) != null)
		pila.mete(v);
        }

        /* Nos dice si hay un elemento siguiente. */
        @Override public boolean hasNext() {
            // Aquí va su código.
	    return !pila.esVacia();
        }

        /* Regresa el siguiente elemento en orden DFS in-order. */
        @Override public T next() {
            // Aquí va su código.
	    Vertice v = pila.saca();
            if(v.derecho != null) {
                Vertice w = v.derecho;
		pila.mete(w);
                while((w = w.izquierdo) != null)
                    pila.mete(w);
	    }

            return v.elemento;
        }
    }

    /**
     * El vértice del último elemento agegado. Este vértice sólo se puede
     * garantizar que existe <em>inmediatamente</em> después de haber agregado
     * un elemento al árbol. Si cualquier operación distinta a agregar sobre el
     * árbol se ejecuta después de haber agregado un elemento, el estado de esta
     * variable es indefinido.
     */
    protected Vertice ultimoAgregado;

    /**
     * Constructor sin parámetros. Para no perder el constructor sin parámetros
     * de {@link ArbolBinario}.
     */
    public ArbolBinarioOrdenado() { super(); }

    /**
     * Construye un árbol binario ordenado a partir de una colección. El árbol
     * binario ordenado tiene los mismos elementos que la colección recibida.
     * @param coleccion la colección a partir de la cual creamos el árbol
     *        binario ordenado.
     */
    public ArbolBinarioOrdenado(Coleccion<T> coleccion) {
        super(coleccion);
    }

    /**
     * Agrega un nuevo elemento al árbol. El árbol conserva su orden in-order.
     * @param elemento el elemento a agregar.
     */
    @Override public void agrega(T elemento) {
        // Aquí va su código.
	if(elemento == null)
            throw new IllegalArgumentException("Elemento no válido.");
	Vertice v = nuevoVertice(elemento);
        elementos++;
	
        if(raiz == null)
            raiz = v;
        else
            agrega(raiz, v);
	    
        ultimoAgregado = v;
    }

    /**
     *
     */
     private void agrega(Vertice a, Vertice b) {
	 if(b.elemento.compareTo(a.elemento) <= 0) {
            if(a.izquierdo == null) {
                a.izquierdo = b;
                b.padre = a;
            } else
                agrega(a.izquierdo, b);
        } else {
            if(a.derecho == null) {
                a.derecho = b;
                b.padre = a;
            } else
                agrega(a.derecho, b);
        }
     }

    /**
     * Elimina un elemento. Si el elemento no está en el árbol, no hace nada; si
     * está varias veces, elimina el primero que encuentre (in-order). El árbol
     * conserva su orden in-order.
     * @param elemento el elemento a eliminar.
     */
    @Override public void elimina(T elemento) {
        // Aquí va su código.
	Vertice v = vertice(busca(elemento));
        if(v == null)
            return;
	elementos--;
	
        if(v.izquierdo != null && v.derecho != null)
            v = intercambiaEliminable(v);
        eliminaVertice(v);
    }

    /**
     * Intercambia el elemento de un vértice con dos hijos distintos de
     * <code>null</code> con el elemento de un descendiente que tenga a lo más
     * un hijo.
     * @param vertice un vértice con dos hijos distintos de <code>null</code>.
     * @return el vértice descendiente con el que vértice recibido se
     *         intercambió. El vértice regresado tiene a lo más un hijo distinto
     *         de <code>null</code>.
     */
    protected Vertice intercambiaEliminable(Vertice vertice) {
        // Aquí va su código.
	Vertice m = maximoSubarbol(vertice.izquierdo);
        T e = m.elemento;
        m.elemento = vertice.elemento;
        vertice.elemento = e;
	
        return m;
    }

        /**
     *
     */
    private Vertice maximoSubarbol(Vertice v) {
        if (v.derecho == null)
            return v;
        return maximoSubarbol(v.derecho);
    }

    /**
     * Elimina un vértice que a lo más tiene un hijo distinto de
     * <code>null</code> subiendo ese hijo (si existe).
     * @param vertice el vértice a eliminar; debe tener a lo más un hijo
     *                distinto de <code>null</code>.
     */
    protected void eliminaVertice(Vertice vertice) {
        // Aquí va su código.
	Vertice s = (vertice.izquierdo != null) ? vertice.izquierdo : vertice.derecho;
        if(vertice.padre == null)
	    raiz = s;
	else
	    if(vertice.padre.izquierdo == vertice)
		vertice.padre.izquierdo = s;
	    else
		vertice.padre.derecho = s;
	if(s != null)
	    s.padre = vertice.padre;
    }

    /**
     * Busca un elemento en el árbol recorriéndolo in-order. Si lo encuentra,
     * regresa el vértice que lo contiene; si no, regresa <code>null</code>.
     * @param elemento el elemento a buscar.
     * @return un vértice que contiene al elemento buscado si lo
     *         encuentra; <code>null</code> en otro caso.
     */
    @Override public VerticeArbolBinario<T> busca(T elemento) {
        // Aquí va su código.
	return busca(raiz, elemento);
    }

    /**
     *
     */
    private VerticeArbolBinario<T> busca(Vertice v, T e) {
	if (v == null)
            return null;
	int c = e.compareTo(v.elemento);
        if(c == 0)
            return v;
	if(c <= 0)
            return busca(v.izquierdo, e);
	
	return busca(v.derecho, e);
    }

    /**
     * Regresa el vértice que contiene el último elemento agregado al
     * árbol. Este método sólo se puede garantizar que funcione
     * <em>inmediatamente</em> después de haber invocado al método {@link
     * agrega}. Si cualquier operación distinta a agregar sobre el árbol se
     * ejecuta después de haber agregado un elemento, el comportamiento de este
     * método es indefinido.
     * @return el vértice que contiene el último elemento agregado al árbol, si
     *         el método es invocado inmediatamente después de agregar un
     *         elemento al árbol.
     */
    public VerticeArbolBinario<T> getUltimoVerticeAgregado() {
        return ultimoAgregado;
    }

    /**
     * Gira el árbol a la derecha sobre el vértice recibido. Si el vértice no
     * tiene hijo izquierdo, el método no hace nada.
     * @param vertice el vértice sobre el que vamos a girar.
     */
    public void giraDerecha(VerticeArbolBinario<T> vertice) {
        // Aquí va su código.
	Vertice a = vertice(vertice);
        if(a.izquierdo == null)
            return;
        Vertice s = a.izquierdo;
        s.padre = a.padre;
        if(a.padre == null)
            raiz = s;
        else {
            if(a.padre.izquierdo == a)
                a.padre.izquierdo = s;
            else
                a.padre.derecho = s;
        }
	
        a.izquierdo = s.derecho;
        if(a.izquierdo != null)
            a.izquierdo.padre = a;
        s.derecho = a;
        a.padre = s;
    }

    /**
     * Gira el árbol a la izquierda sobre el vértice recibido. Si el vértice no
     * tiene hijo derecho, el método no hace nada.
     * @param vertice el vértice sobre el que vamos a girar.
     */
    public void giraIzquierda(VerticeArbolBinario<T> vertice) {
        // Aquí va su código.
	Vertice a = vertice(vertice);
        if(a.derecho == null)
            return;
        Vertice s = a.derecho;
        s.padre = a.padre;
        if(a.padre == null)
            raiz = s;
        else {
            if(a.padre.derecho == a)
                a.padre.derecho = s;
            else
                a.padre.izquierdo = s;
        }

        a.derecho = s.izquierdo;
        if(a.derecho != null)
            a.derecho.padre = a;
        s.izquierdo = a;
        a.padre = s;
    }

    /**
     * Realiza un recorrido DFS <em>pre-order</em> en el árbol, ejecutando la
     * acción recibida en cada elemento del árbol.
     * @param accion la acción a realizar en cada elemento del árbol.
     */
    public void dfsPreOrder(AccionVerticeArbolBinario<T> accion) {
        // Aquí va su código.
	dfsPreOrder(raiz, accion);
    }

    /**
     *
     */
    private void dfsPreOrder(Vertice v, AccionVerticeArbolBinario<T> a) {
        if (v == null)
            return;
        a.actua(v);
        dfsPreOrder(v.izquierdo, a);
        dfsPreOrder(v.derecho, a);
    }
    
    /**
     * Realiza un recorrido DFS <em>in-order</em> en el árbol, ejecutando la
     * acción recibida en cada elemento del árbol.
     * @param accion la acción a realizar en cada elemento del árbol.
     */
    public void dfsInOrder(AccionVerticeArbolBinario<T> accion) {
        // Aquí va su código.
	dfsInOrder(raiz, accion);
    }

    /**
     *
     */
    private void dfsInOrder(Vertice v, AccionVerticeArbolBinario<T> a) {
        if (v == null)
            return;
	dfsInOrder(v.izquierdo, a);
	a.actua(v);
	dfsInOrder(v.derecho, a);
    }
    
    /**
     * Realiza un recorrido DFS <em>post-order</em> en el árbol, ejecutando la
     * acción recibida en cada elemento del árbol.
     * @param accion la acción a realizar en cada elemento del árbol.
     */
    public void dfsPostOrder(AccionVerticeArbolBinario<T> accion) {
        // Aquí va su código.
	dfsPostOrder(raiz, accion);
    }

    /**
     *
     */
    private void dfsPostOrder(Vertice v, AccionVerticeArbolBinario<T> a) {
        if (v == null)
            return;
	dfsPostOrder(v.izquierdo, a);
	dfsPostOrder(v.derecho, a);
	a.actua(v);
    }

    /**
     * Regresa un iterador para iterar el árbol. El árbol se itera en orden.
     * @return un iterador para iterar el árbol.
     */
    @Override public Iterator<T> iterator() {
        return new Iterador();
    }
}
