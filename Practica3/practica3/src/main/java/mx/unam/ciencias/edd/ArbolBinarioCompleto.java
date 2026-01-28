package mx.unam.ciencias.edd;

import java.util.Iterator;

/**
 * <p>Clase para árboles binarios completos.</p>
 *
 * <p>Un árbol binario completo agrega y elimina elementos de tal forma que el
 * árbol siempre es lo más cercano posible a estar lleno.</p>
 */
public class ArbolBinarioCompleto<T> extends ArbolBinario<T> {

    /* Clase interna privada para iteradores. */
    private class Iterador implements Iterator<T> {

        /* Cola para recorrer los vértices en BFS. */
        private Cola<Vertice> cola;

        /* Inicializa al iterador. */
        private Iterador() {
            // Aquí va su código.
	    cola = new Cola<Vertice>();
	    
	    if(raiz != null)
		cola.mete(raiz);
        }

        /* Nos dice si hay un elemento siguiente. */
        @Override public boolean hasNext() {
            // Aquí va su código.
	    return !cola.esVacia();
        }

        /* Regresa el siguiente elemento en orden BFS. */
        @Override public T next() {
            // Aquí va su código.
	    Vertice actual = cola.saca();
	    
	    if (actual.izquierdo != null)
		cola.mete(actual.izquierdo);
	    
	    if (actual.derecho != null)
		cola.mete(actual.derecho);
	    
	    return actual.elemento;
	}
    }

    /**
     * Constructor sin parámetros. Para no perder el constructor sin parámetros
     * de {@link ArbolBinario}.
     */
    public ArbolBinarioCompleto() { super(); }
    
     /** árbol
     * binario completo tiene los mismos elementos que la colección recibida.
     * @param coleccion la colección a partir de la cual creamos el árbol
     *        binario completo.
     */
    public ArbolBinarioCompleto(Coleccion<T> coleccion) {
        super(coleccion);
    }

    /**
     * Agrega un elemento al árbol binario completo. El nuevo elemento se coloca
     * a la derecha del último nivel, o a la izquierda de un nuevo nivel.
     * @param elemento el elemento a agregar al árbol.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    @Override public void agrega(T elemento) {
        // Aquí va su código.
	 if (elemento == null)
            throw new IllegalArgumentException("Elemento igual a null.");

       Vertice  verticeN  = nuevoVertice(elemento);
        elementos++;

        if (raiz == null) {
            raiz = verticeN;
            return;
        }

        Vertice vertice = vertice(verticeHo());
        verticeN.padre = vertice;

        if (vertice.izquierdo == null)
            vertice.izquierdo = verticeN;
        else
            vertice.derecho = verticeN;	    
    }

    /**
     * Elimina un elemento del árbol. El elemento a eliminar cambia lugares con
     * el último elemento del árbol al recorrerlo por BFS, y entonces es
     * eliminado.
     * @param elemento el elemento a eliminar.
     */
    @Override public void elimina(T elemento) {
        // Aquí va su código.
        Vertice vertice = vertice(busca(elemento));

        if (vertice == null)
            return;

        elementos--;

        if (elementos == 0) {
            raiz = null;
            return;
        }

        Vertice uVertice = vertice(ultimoVertice());
        vertice.elemento = uVertice.elemento;

        if (uVertice.padre.izquierdo == uVertice)
            uVertice.padre.izquierdo = null;
        else
            uVertice.padre.derecho = null;
    }

    /**
     * Regresa la altura del árbol. La altura de un árbol binario completo
     * siempre es ⌊log<sub>2</sub><em>n</em>⌋.
     * @return la altura del árbol.
     */
    @Override public int altura() {
        // Aquí va su código.
	return altura(elementos);	
    }

    /**
     * Realiza un recorrido BFS en el árbol, ejecutando la acción recibida en
     * cada elemento del árbol.
     * @param accion la acción a realizar en cada elemento del árbol.
     */
    public void bfs(AccionVerticeArbolBinario<T> accion) {
        // Aquí va su código.
	 if (raiz == null)
            return;

        Cola<Vertice> cola = new Cola<Vertice>();
        cola.mete(raiz);

        Vertice vertice;
        while (!cola.esVacia()) {
            vertice = cola.saca();
            accion.actua(vertice);

            if (vertice.izquierdo != null)
                cola.mete(vertice.izquierdo);

            if (vertice.derecho != null)
                cola.mete(vertice.derecho);
        }
    }

    /**
     * Regresa un iterador para iterar el árbol. El árbol se itera en orden BFS.
     * @return un iterador para iterar el árbol.
     */
    @Override public Iterator<T> iterator() {
        return new Iterador();
    }

     private VerticeArbolBinario<T> verticeHo() {
        Pila<Boolean> rec = new Pila<>();
        Vertice vertice, temp;
        vertice = temp = raiz;
        int aux = elementos;

        while (aux > 1) {
            rec.mete((aux & 1) == 0);
            aux >>= 1;
        }

        while (temp != null) {
            vertice = temp;
            if (rec.saca())
		temp = temp.izquierdo;
	    else
		temp = temp.derecho;
        }

        return vertice;
    }

    private int altura(int cE) {
	if(cE == 0){
	    return -1;
	}
	
	int h;
	for (h = 0; cE > 1; h++) {
	    cE /= 2;
	}
	
	return h;
    }

    
    private VerticeArbolBinario<T> ultimoVertice() {
	Cola<Vertice> cola = new Cola<Vertice>();
        cola.mete(raiz);
        Vertice uVertice = raiz;
        Vertice verticeA;

        while (!cola.esVacia()) {
            verticeA = cola.saca();
            uVertice = verticeA;

            if (verticeA.izquierdo != null)
                cola.mete(verticeA.izquierdo);

            if (verticeA.derecho != null)
                cola.mete(verticeA.derecho);
        }

        return uVertice;
    }
}
