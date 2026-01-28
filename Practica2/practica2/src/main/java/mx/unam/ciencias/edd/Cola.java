package mx.unam.ciencias.edd;

/**
 * Clase para colas genéricas.
 */
public class Cola<T> extends MeteSaca<T> {

    /**
     * Regresa una representación en cadena de la cola.
     * @return una representación en cadena de la cola.
     */
    @Override public String toString() {
        // Aquí va su código.
	if (esVacia()){
	    return "";
	}
	StringBuffer sb = new StringBuffer();

	Nodo  nodoA = cabeza;

	while (nodoA != null){
	    sb.append(nodoA.elemento + ",");
	    nodoA = nodoA.siguiente;
	}
	
	return sb.toString();

    }

    /**
     * Agrega un elemento al final de la cola.
     * @param elemento el elemento a agregar.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    @Override public void mete(T elemento) {
        // Aquí va su código.
	if(elemento == null ){
	    throw new IllegalArgumentException("Elememto no puede ser null");
	}
	Nodo n = new Nodo(elemento);

	if(cabeza==null){
	    cabeza = n;
	    rabo = n;
	} else {
	    rabo.siguiente = n;
	    rabo = n;
	}
    }
}
