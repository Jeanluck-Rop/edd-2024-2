package mx.unam.ciencias.edd;

/**
 * Clase para pilas genéricas.
 */
public class Pila<T> extends MeteSaca<T> {

    /**
     * Regresa una representación en cadena de la pila.
     * @return una representación en cadena de la pila.
     */
    @Override public String toString() {
        // Aquí va su código.
	if (esVacia()){
	    return "";
	}
	StringBuffer sb = new StringBuffer();

	Nodo  nodoA = cabeza;

	while (nodoA != null){
	    sb.append(nodoA.elemento + "\n");
	    nodoA = nodoA.siguiente;
	}
	
	return sb.toString();
    }

    /**
     * Agrega un elemento al tope de la pila.
     * @param elemento el elemento a agregar.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    @Override public void mete(T elemento) {
        // Aquí va su código.
	if(elemento == null){
	    throw new IllegalArgumentException("Elememto no puede ser null");
	}
	Nodo n = new Nodo(elemento);
	
	if(cabeza == null){
	    cabeza = n;
	    rabo = n;
	} else {
	    n.siguiente = cabeza;
	    cabeza = n;
	}	
    }
}
