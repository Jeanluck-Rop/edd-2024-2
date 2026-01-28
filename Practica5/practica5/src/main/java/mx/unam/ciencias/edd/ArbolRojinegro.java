package mx.unam.ciencias.edd;

/**
 * Clase para árboles rojinegros. Un árbol rojinegro cumple las siguientes
 * propiedades:
 *
 * <ol>
 *  <li>Todos los vértices son NEGROS o ROJOS.</li>
 *  <li>La raíz es NEGRA.</li>
 *  <li>Todas las hojas (<code>null</code>) son NEGRAS (al igual que la raíz).</li>
 *  <li>Un vértice ROJO siempre tiene dos hijos NEGROS.</li>
 *  <li>Todo camino de un vértice a alguna de sus hojas descendientes tiene el
 *      mismo número de vértices NEGROS.</li>
 * </ol>
 *
 * Los árboles rojinegros se autobalancean.
 */
public class ArbolRojinegro<T extends Comparable<T>>
    extends ArbolBinarioOrdenado<T> {

    /**
     * Clase interna protegida para vértices.
     */
    protected class VerticeRojinegro extends Vertice {

        /** El color del vértice. */
        public Color color;

        /**
         * Constructor único que recibe un elemento.
         * @param elemento el elemento del vértice.
         */
        public VerticeRojinegro(T elemento) {
            // Aquí va su código.
	    super(elemento);
	    color = Color.NINGUNO;
        }

        /**
         * Regresa una representación en cadena del vértice rojinegro.
         * @return una representación en cadena del vértice rojinegro.
         */
        @Override public String toString() {
            // Aquí va su código.
	    if(color == Color.ROJO)
		return String.format("R{%s}", elemento.toString());
	    return String.format("N{%s}", elemento.toString());
        }

        /**
         * Compara el vértice con otro objeto. La comparación es
         * <em>recursiva</em>.
         * @param objeto el objeto con el cual se comparará el vértice.
         * @return <code>true</code> si el objeto es instancia de la clase
         *         {@link VerticeRojinegro}, su elemento es igual al elemento de
         *         éste vértice, los descendientes de ambos son recursivamente
         *         iguales, y los colores son iguales; <code>false</code> en
         *         otro caso.
         */
        @Override public boolean equals(Object objeto) {
            if (objeto == null || getClass() != objeto.getClass())
                return false;
            @SuppressWarnings("unchecked")
                VerticeRojinegro vertice = (VerticeRojinegro)objeto;
            // Aquí va su código.
	    return (color == vertice.color && super.equals(objeto));
        }
    }

    /**
     * Constructor sin parámetros. Para no perder el constructor sin parámetros
     * de {@link ArbolBinarioOrdenado}.
     */
    public ArbolRojinegro() { super(); }

    /**
     * Construye un árbol rojinegro a partir de una colección. El árbol
     * rojinegro tiene los mismos elementos que la colección recibida.
     * @param coleccion la colección a partir de la cual creamos el árbol
     *        rojinegro.
     */
    public ArbolRojinegro(Coleccion<T> coleccion) {
        // Aquí va su código.
	super(coleccion);
    }

    /**
     * Construye un nuevo vértice, usando una instancia de {@link
     * VerticeRojinegro}.
     * @param elemento el elemento dentro del vértice.
     * @return un nuevo vértice rojinegro con el elemento recibido dentro del mismo.
     */
    @Override protected Vertice nuevoVertice(T elemento) {
        // Aquí va su código.
	return new VerticeRojinegro(elemento);
    }

    /**
     * Regresa el color del vértice rojinegro.
     * @param vertice el vértice del que queremos el color.
     * @return el color del vértice rojinegro.
     * @throws ClassCastException si el vértice no es instancia de {@link
     *         VerticeRojinegro}.
     */
    public Color getColor(VerticeArbolBinario<T> vertice) {
        // Aquí va su código.
	return rojinegro(vertice).color;
    }

    /**
     *
     */
    private VerticeRojinegro rojinegro(VerticeArbolBinario<T> v) {
        return (VerticeRojinegro)v;
    }
    
    /**
     * Agrega un nuevo elemento al árbol. El método invoca al método {@link
     * ArbolBinarioOrdenado#agrega}, y después balancea el árbol recoloreando
     * vértices y girando el árbol como sea necesario.
     * @param elemento el elemento a agregar.
     */
    @Override public void agrega(T elemento) {
        // Aquí va su código.
	super.agrega(elemento);
	VerticeRojinegro vrn = rojinegro(ultimoAgregado);
	vrn.color = Color.ROJO;
	rebalancea(vrn);
    }

    /**
     *
     */
    private void rebalancea(VerticeRojinegro vrn) {
	//Caso 1:
	if(vrn.padre == null) {
	    vrn.color = Color.NEGRO;
	    return;
	}
	
	VerticeRojinegro padresanto = rojinegro(vrn.padre);

	//Caso 2:
	if(nword(padresanto) == Color.NEGRO)
	    return;
	
	VerticeRojinegro awelo = rojinegro(padresanto.padre);
	VerticeRojinegro t =
	    rojinegro(izq(padresanto) ? awelo.derecho : awelo.izquierdo);
		
	//Caso 3:
	if(rojo(t)) {
	    t.color = Color.NEGRO;
	    padresanto.color = Color.NEGRO;
	    awelo.color = Color.ROJO;
	    rebalancea(awelo);
	    return;
	}

	//Caso 4:
	if(!izq(padresanto) && izq(vrn)) {
	    super.giraDerecha(padresanto);
	    VerticeRojinegro x = vrn;
	    vrn = padresanto;
	    padresanto = x;
	} else if(izq(padresanto) && !izq(vrn)) {
	    super.giraIzquierda(padresanto);
	    VerticeRojinegro x = vrn;
	    vrn = padresanto;
	    padresanto = x;
	}

	//Caso 5:
	padresanto.color = Color.NEGRO;
	awelo.color = Color.ROJO;
	if(izq(vrn))
	    super.giraDerecha(awelo);
	else
	    super.giraIzquierda(awelo);
    }
    
    /**
     * Elimina un elemento del árbol. El método elimina el vértice que contiene
     * el elemento, y recolorea y gira el árbol como sea necesario para
     * rebalancearlo.
     * @param elemento el elemento a eliminar del árbol.
     */
    @Override public void elimina(T elemento) {
        // Aquí va su código.
	VerticeRojinegro v = rojinegro(busca(elemento));
	VerticeRojinegro ghost = null;
	VerticeRojinegro h;
        if(v == null)
            return;
	
	elementos--;

	if(v.izquierdo != null && v.derecho != null)
	    v = rojinegro(intercambiaEliminable(v));
	if(v.izquierdo == null && v.derecho == null){
	    ghost = rojinegro(nuevoVertice(null));
	    ghost.color = Color.NEGRO;
	    ghost.padre = v;
	    v.izquierdo = ghost;
	    h = ghost;
	} else
	    h = rojinegro(v.izquierdo != null ? v.izquierdo : v.derecho);
	
	eliminaVertice(v);
	
	if(rojo(h) || rojo(v))
	    h.color = Color.NEGRO;
	else
	    rebalanceo(h);
	if(ghost != null)
	    eliminaVertice(ghost);
    }

    /**
     *
     */
    private void rebalanceo(VerticeRojinegro vrn) {
	//Caso 1:
	if(vrn.padre == null)
	    return;
	VerticeRojinegro padresanto = rojinegro(vrn.padre);
	VerticeRojinegro bro =
	    rojinegro(izq(vrn) ? padresanto.derecho : padresanto.izquierdo);
	
	//Caso 2:
	if(rojo(bro)) {
	    padresanto.color = Color.ROJO;
	    bro.color = Color.NEGRO;
	    if(izq(vrn))
		super.giraIzquierda(padresanto);
	    else
		super.giraDerecha(padresanto);
	    padresanto = rojinegro(vrn.padre);
	    bro = rojinegro(izq(vrn) ?
			    padresanto.derecho : padresanto.izquierdo);
	}

	VerticeRojinegro s1 = rojinegro(bro.izquierdo);
	VerticeRojinegro s2 = rojinegro(bro.derecho);

	//Caso 3:
	if(nword(padresanto) == Color.NEGRO && nword(bro) == Color.NEGRO &&
	   nword(s1) == Color.NEGRO && nword(s2) == Color.NEGRO) {
	    bro.color = Color.ROJO;
	    rebalanceo(padresanto);
	    return;
	}

	//Caso 4:
	if(nword(bro) == Color.NEGRO && nword(s1) == Color.NEGRO &&
	   nword(s2) == Color.NEGRO && rojo(padresanto)) {
	    bro.color = Color.ROJO;
	    padresanto.color = Color.NEGRO;
	    return;
	}

	//Caso 5:
	if((izq(vrn) && rojo(s1) && nword(s2) == Color.NEGRO) ||
	        (!izq(vrn) && nword(s1) == Color.NEGRO && rojo(s2))) {
	    bro.color = Color.ROJO;
	    
	    if(rojo(s2))
		s2.color = Color.NEGRO;
	    if(rojo(s1))
		s1.color = Color.NEGRO;
	    if(izq(vrn))
		super.giraDerecha(bro);
	    else
		super.giraIzquierda(bro);

	    bro = rojinegro(izq(vrn) ?
			    padresanto.derecho : padresanto.izquierdo);
	    s1 = rojinegro(bro.izquierdo);
	    s2 = rojinegro(bro.derecho);
	}

	//Caso 6:
        bro.color = padresanto.color;
	padresanto.color = Color.NEGRO;
	if(izq(vrn)) {
	    s2.color = Color.NEGRO;
	    super.giraIzquierda(padresanto);
	} else {
	    s1.color = Color.NEGRO;
	    super.giraDerecha(padresanto);
	}
    }

    /**
     *
     */
    private boolean izq(Vertice v) {
	return v.padre.izquierdo == v;
    }
    
    /**
     *
     */
    private boolean rojo(VerticeRojinegro v) {
	return (v != null && v.color == Color.ROJO);
    }

    /**
     *
     */
    private Color nword(VerticeRojinegro v) {
	return v != null ? v.color : Color.NEGRO;
    }

    /**
     * Lanza la excepción {@link UnsupportedOperationException}: los árboles
     * rojinegros no pueden ser girados a la izquierda por los usuarios de la
     * clase, porque se desbalancean.
     * @param vertice el vértice sobre el que se quiere girar.
     * @throws UnsupportedOperationException siempre.
     */
    @Override public void giraIzquierda(VerticeArbolBinario<T> vertice) {
        throw new UnsupportedOperationException("Los árboles rojinegros no " +
                                                "pueden girar a la izquierda " +
                                                "por el usuario.");
    }

    /**
     * Lanza la excepción {@link UnsupportedOperationException}: los árboles
     * rojinegros no pueden ser girados a la derecha por los usuarios de la
     * clase, porque se desbalancean.
     * @param vertice el vértice sobre el que se quiere girar.
     * @throws UnsupportedOperationException siempre.
     */
    @Override public void giraDerecha(VerticeArbolBinario<T> vertice) {
        throw new UnsupportedOperationException("Los árboles rojinegros no " +
                                                "pueden girar a la derecha " +
                                                "por el usuario.");
    }
}
