package mx.unam.ciencias.edd;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * <p>Clase genérica para listas doblemente ligadas.</p>
 *
 * <p>Las listas nos permiten agregar elementos al inicio o final de la lista,
 * eliminar elementos de la lista, comprobar si un elemento está o no en la
 * lista, y otras operaciones básicas.</p>
 *
 * <p>Las listas no aceptan a <code>null</code> como elemento.</p>
 *
 * @param <T> El tipo de los elementos de la lista.
 */
public class Lista<T> implements Coleccion<T> {

    /* Clase interna privada para nodos. */
    private class Nodo {
        /* El elemento del nodo. */
        private T elemento;
        /* El nodo anterior. */
        private Nodo anterior;
        /* El nodo siguiente. */
        private Nodo siguiente;

        /* Construye un nodo con un elemento. */
        private Nodo(T elemento) {
            // Aquí va su código.
	    this.elemento = elemento;
        }
    }

    /* Clase interna privada para iteradores. */
    private class Iterador implements IteradorLista<T> {
        /* El nodo anterior. */
        private Nodo anterior;
        /* El nodo siguiente. */
        private Nodo siguiente;

        /* Construye un nuevo iterador. */
        private Iterador() {
            // Aquí va su código.
	    this.siguiente = cabeza;

        }

        /* Nos dice si hay un elemento siguiente. */
        @Override public boolean hasNext() {
            // Aquí va su código.
	       return siguiente != null;
        }

        /* Nos da el elemento siguiente. */
        @Override public T next() {
            // Aquí va su código.
	    if(!hasNext()){
		throw new NoSuchElementException("Sin elementos");
	    }
	     T s = siguiente.elemento;
	     anterior = siguiente;
	     siguiente = siguiente.siguiente;
	     return s;

        }

        /* Nos dice si hay un elemento anterior. */
        @Override public boolean hasPrevious() {
            // Aquí va su código.
	       return anterior != null;
        }

        /* Nos da el elemento anterior. */
        @Override public T previous() {
            // Aquí va su código.
	     if(!hasPrevious()){
		 throw new NoSuchElementException("Sin elementos");
	    }
	    T  a = anterior.elemento;
	    siguiente = anterior;
	    anterior = anterior.anterior;
	    return a;

        }

        /* Mueve el iterador al inicio de la lista. */
        @Override public void start() {
            // Aquí va su código.
	    this.anterior = null;
	    this.siguiente = cabeza;
        }

        /* Mueve el iterador al final de la lista. */
        @Override public void end() {
            // Aquí va su código.
	    this.siguiente = null;
	    this.anterior = rabo;
        }
    }

    /* Primer elemento de la lista. */
    private Nodo cabeza;
    /* Último elemento de la lista. */
    private Nodo rabo;
    /* Número de elementos en la lista. */
    private int longitud;

    /**
     * Regresa la longitud de la lista. El método es idéntico a {@link
     * #getElementos}.
     * @return la longitud de la lista, el número de elementos que contiene.
     */
    public int getLongitud() {
        // Aquí va su código.
	return longitud;
    }

    /**
     * Regresa el número elementos en la lista. El método es idéntico a {@link
     * #getLongitud}.
     * @return el número elementos en la lista.
     */
    @Override public int getElementos() {
        // Aquí va su código.
	return longitud;
    }

    /**
     * Nos dice si la lista es vacía.
     * @return <code>true</code> si la lista es vacía, <code>false</code> en
     *         otro caso.
     */
    @Override public boolean esVacia() {
        // Aquí va su código.
	return cabeza == null;
    }

    /**
     * Agrega un elemento a la lista. Si la lista no tiene elementos, el
     * elemento a agregar será el primero y último. El método es idéntico a
     * {@link #agregaFinal}.
     * @param elemento el elemento a agregar.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    @Override public void agrega(T elemento) {
        // Aquí va su código.	
	if(elemento == null){
	    throw new IllegalArgumentException("Elememto no puede ser null");
	}
	Nodo n = new Nodo(elemento);
	longitud ++;

	if(cabeza==null){
	    cabeza = n;
	    rabo = n;
	} else {
	    rabo.siguiente = n;
	    n.anterior = rabo;
	    rabo = n;
	}

    }

    /**
     * Agrega un elemento al final de la lista. Si la lista no tiene elementos,
     * el elemento a agregar será el primero y último.
     * @param elemento el elemento a agregar.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    public void agregaFinal(T elemento) {
        // Aquí va su código.
	if(elemento == null){
	    throw new IllegalArgumentException("Elememto no puede ser null");
	}
	Nodo n = new Nodo(elemento);
	longitud++;

	if(cabeza==null){
	    cabeza = n;
	    rabo = n;
	} else {
	    rabo.siguiente = n;
	    n.anterior = rabo;
	    rabo = n;
	}

    }

    /**
     * Agrega un elemento al inicio de la lista. Si la lista no tiene elementos,
     * el elemento a agregar será el primero y último.
     * @param elemento el elemento a agregar.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    public void agregaInicio(T elemento) {
        // Aquí va su código.
	if(elemento == null){
	    throw new IllegalArgumentException("Elememto no puede ser null");
	}
	Nodo n = new Nodo(elemento);
	longitud++;

	if(cabeza == null){
	    cabeza = n;
	    rabo = n;
	} else {
	    cabeza.anterior = n;
	    n.siguiente = cabeza;
	    cabeza = n;
	}

    }

    /**
     * Inserta un elemento en un índice explícito.
     *
     * Si el índice es menor o igual que cero, el elemento se agrega al inicio
     * de la lista. Si el índice es mayor o igual que el número de elementos en
     * la lista, el elemento se agrega al fina de la misma. En otro caso,
     * después de mandar llamar el método, el elemento tendrá el índice que se
     * especifica en la lista.
     * @param i el índice dónde insertar el elemento. Si es menor que 0 el
     *          elemento se agrega al inicio de la lista, y si es mayor o igual
     *          que el número de elementos en la lista se agrega al final.
     * @param elemento el elemento a insertar.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    public void inserta(int i, T elemento) {
        // Aquí va su código.
	if (elemento == null){
	    throw new IllegalArgumentException("Elemento vacio");
	}
       	if(i <= 0 ){
	    agregaInicio(elemento);
	    
	} else if (i >= longitud ){
	    agregaFinal(elemento);
	} else{
	    Nodo n = buscaNodo(get(i));
	    Nodo v = new Nodo(elemento);
	    n.anterior.siguiente = v;
	    v.anterior = n.anterior;
	    n.anterior = v;
	    v.siguiente = n;
	    longitud++;
	}

    }

    /**
     * Elimina un elemento de la lista. Si el elemento no está contenido en la
     * lista, el método no la modifica.
     * @param elemento el elemento a eliminar.
     */
    @Override public void elimina(T elemento) {
        // Aquí va su código.
	if (esVacia() || elemento == null){
	    return;
	}
	Nodo nE = buscaNodo(elemento);

	if (nE == null){
	     throw new NoSuchElementException("Elemento vacio");
	}

	if (nE == cabeza){
	    eliminaPrimero();
	    return;
	}

	if (nE == rabo){
	    eliminaUltimo();
	    return;
	}

	if(nE != cabeza && nE != rabo){
	    nE.anterior.siguiente = nE.siguiente;
	    nE.siguiente.anterior = nE.anterior;
	    longitud--;
	}
	

    }

    /**
     * Elimina el primer elemento de la lista y lo regresa.
     * @return el primer elemento de la lista antes de eliminarlo.
     * @throws NoSuchElementException si la lista es vacía.
     */
    public T eliminaPrimero() {
        // Aquí va su código.
	if (esVacia()){
	    throw new NoSuchElementException("La lista es vacía");
	} else{
	    T r = getPrimero();
	    
	    if (longitud == 1){
		cabeza = rabo = null;
	    } else {
		cabeza = cabeza.siguiente;
		cabeza.anterior = null;
	    }
	    longitud--;
	    return r;
	    
	}

    }

    /**
     * Elimina el último elemento de la lista y lo regresa.
     * @return el último elemento de la lista antes de eliminarlo.
     * @throws NoSuchElementException si la lista es vacía.
     */
    public T eliminaUltimo() {
        // Aquí va su código.
	if (esVacia()){
	    throw new NoSuchElementException("La lista es vacía");
	} else{
	    T r = getUltimo();

	    if (longitud == 1){
		cabeza = rabo = null;
	    } else {
		rabo = rabo.anterior;
		rabo.siguiente = null;
	    }
	    longitud--;
	    return r;
	    
	}


    }

    /**
     * Nos dice si un elemento está en la lista.
     * @param elemento el elemento que queremos saber si está en la lista.
     * @return <code>true</code> si <code>elemento</code> está en la lista,
     *         <code>false</code> en otro caso.
     */
    @Override public boolean contiene(T elemento) {
        // Aquí va su código.
	return buscaNodo(elemento) != null;
    }

    /**
     * Regresa la reversa de la lista.
     * @return una nueva lista que es la reversa la que manda llamar el método.
     */
    public Lista<T> reversa() {
        // Aquí va su código.
	Lista<T> listaR = new Lista<>();
	Nodo aux = rabo;

	while(aux != null ){
	    listaR.agrega(aux.elemento);
	    aux = aux.anterior;
	}
	return listaR;

    }

    /**
     * Regresa una copia de la lista. La copia tiene los mismos elementos que la
     * lista que manda llamar el método, en el mismo orden.
     * @return una copiad de la lista.
     */
    public Lista<T> copia() {
        // Aquí va su código.
	Lista<T> listaC = new Lista<>();
	Nodo aux = cabeza;

	while(aux != null){
	    listaC.agrega(aux.elemento);
	    aux = aux.siguiente;
	}
	return listaC;
	
    }

    /**
     * Limpia la lista de elementos, dejándola vacía.
     */
    @Override public void limpia() {
        // Aquí va su código.
	if(esVacia()){
	    return;
	} 
	 cabeza = rabo = null;
	 longitud = 0;
    }

    /**
     * Regresa el primer elemento de la lista.
     * @return el primer elemento de la lista.
     * @throws NoSuchElementException si la lista es vacía.
     */
    public T getPrimero() {
        // Aquí va su código.
	if (cabeza == null){
	    throw new NoSuchElementException("La lista es vacía");
	}
	return cabeza.elemento;

    }

    /**
     * Regresa el último elemento de la lista.
     * @return el primer elemento de la lista.
     * @throws NoSuchElementException si la lista es vacía.
     */
    public T getUltimo() {
        // Aquí va su código.
	if (esVacia()){
	    throw new NoSuchElementException("La lsta es vacía");
	}
	return rabo.elemento;
    }

    /**
     * Regresa el <em>i</em>-ésimo elemento de la lista.
     * @param i el índice del elemento que queremos.
     * @return el <em>i</em>-ésimo elemento de la lista.
     * @throws ExcepcionIndiceInvalido si <em>i</em> es menor que cero o mayor o
     *         igual que el número de elementos en la lista.
     */
    public T get(int i) {
        // Aquí va su código.
	if (i < 0 || i >= longitud){
	    throw new  ExcepcionIndiceInvalido ("Indice no valido");
	}
	Nodo t = cabeza;
	for (int c = 0; c < i; c++){
	    t = t.siguiente;
	}
	return t.elemento;
    }

    /**
     * Regresa el índice del elemento recibido en la lista.
     * @param elemento el elemento del que se busca el índice.
     * @return el índice del elemento recibido en la lista, o -1 si el elemento
     *         no está contenido en la lista.
     */
    public int indiceDe(T elemento) {
        // Aquí va su código.
	int indice = 0;
	Nodo auxiliar = cabeza;

	while(auxiliar != null){
	    if (auxiliar.elemento.equals(elemento)){
		return indice;
	    }
	    auxiliar = auxiliar.siguiente;
	    indice++;
	}
	return -1;
    }

    /**
     * Regresa una representación en cadena de la lista.
     * @return una representación en cadena de la lista.
     */
    @Override public String toString() {
        // Aquí va su código.
	if (cabeza == null){
	    return "[]";
	}
	StringBuffer sb = new StringBuffer();
	sb.append("[");

	Nodo  nodoA = cabeza;
	sb.append(nodoA.elemento);

	while (nodoA.siguiente != null){
	    sb.append(", ");
	    nodoA = nodoA.siguiente;
	    sb.append(nodoA.elemento);
	}
	sb.append("]");
	return sb.toString();

    }

    /**
     * Nos dice si la lista es igual al objeto recibido.
     * @param objeto el objeto con el que hay que comparar.
     * @return <code>true</code> si la lista es igual al objeto recibido;
     *         <code>false</code> en otro caso.
     */
    @Override public boolean equals(Object objeto) {
        if (objeto == null || getClass() != objeto.getClass())
            return false;
        @SuppressWarnings("unchecked") Lista<T> lista = (Lista<T>)objeto;
        // Aquí va su código.
	if(this.longitud != lista.longitud){
	    return false;
	}

	Nodo nodoA =this.cabeza;
	Nodo nodoB = lista.cabeza;

	while(nodoA != null && nodoB != null){
	    if (!nodoA.elemento.equals(nodoB.elemento)){
		return false;
	    }
	    nodoA = nodoA.siguiente;
	    nodoB = nodoB.siguiente;
	}
	return true;

    }

    /**
     * Regresa un iterador para recorrer la lista en una dirección.
     * @return un iterador para recorrer la lista en una dirección.
     */
    @Override public Iterator<T> iterator() {
        return new Iterador();
    }

    /**
     * Regresa un iterador para recorrer la lista en ambas direcciones.
     * @return un iterador para recorrer la lista en ambas direcciones.
     */
    public IteradorLista<T> iteradorLista() {
        return new Iterador();
    }

    /**
     * Regresa una copia de la lista, pero ordenada. Para poder hacer el
     * ordenamiento, el método necesita una instancia de {@link Comparator} para
     * poder comparar los elementos de la lista.
     * @param comparador el comparador que la lista usará para hacer el
     *                   ordenamiento.
     * @return una copia de la lista, pero ordenada.
     */
    public Lista<T> mergeSort(Comparator<T> comparador) {
        // Aquí va su código.
	Lista<T> copia = this.copia();
	return copia.mergeSort(copia, comparador);
	
    }

    /**
     **/
    private Lista<T> mergeSort(Lista<T> l, Comparator<T> comparador) {
	if (l.esVacia() || l.getLongitud() == 1) {
	    return l;
	}
	int m = l.getLongitud() / 2;
	Lista<T> lU = new Lista<>();
	Lista<T> lD = new Lista<>();
	Nodo n = l.cabeza;

	for (int i = 0; i < m; i++) {
	    lU.agregaFinal(n.elemento);
	    n = n.siguiente;
	}
	
	for (int i = m; i < l.getLongitud(); i++) {
	    lD.agregaFinal(n.elemento);
	    n = n.siguiente;
	}
	return mezcla(mergeSort(lU, comparador), mergeSort(lD, comparador), comparador);
    }

    private static <T> Lista<T> mezcla(Lista<T> izq, Lista<T> der, Comparator<T> comparador) {
	Lista<T> l = new Lista<>();

	while (izq.cabeza != null && der.cabeza != null) {
	    int i = comparador.compare(izq.cabeza.elemento, der.cabeza.elemento);
	    if (i <= 0) {
		l.agregaFinal(izq.eliminaPrimero());
	    } else {
		l.agregaFinal(der.eliminaPrimero());
	    }
	}
	while (izq.cabeza != null) {
	    l.agregaFinal(izq.eliminaPrimero());
	}
	while (der.cabeza != null) {
	    l.agregaFinal(der.eliminaPrimero());
	}
	return l;
    }

    /**
     * Regresa una copia de la lista recibida, pero ordenada. La lista recibida
     * tiene que contener nada más elementos que implementan la interfaz {@link
     * Comparable}.
     * @param <T> tipo del que puede ser la lista.
     * @param lista la lista que se ordenará.
     * @return una copia de la lista recibida, pero ordenada.
     */
    public static <T extends Comparable<T>>
    Lista<T> mergeSort(Lista<T> lista) {
        return lista.mergeSort((a, b) -> a.compareTo(b));
    }

    /**
     * Busca un elemento en la lista ordenada, usando el comparador recibido. El
     * método supone que la lista está ordenada usando el mismo comparador.
     * @param elemento el elemento a buscar.
     * @param comparador el comparador con el que la lista está ordenada.
     * @return <code>true</code> si el elemento está contenido en la lista,
     *         <code>false</code> en otro caso.
     */
    public boolean busquedaLineal(T elemento, Comparator<T> comparador) {
        // Aquí va su código.
	Nodo n = cabeza;
	while (n != null){
	    if (comparador.compare(elemento, n.elemento) == 0)
		return true;
	    if (comparador.compare(elemento, n.elemento) < 0)
		return false;
	    n = n.siguiente;
	}
	return false;
    }

    /**
     * Busca un elemento en una lista ordenada. La lista recibida tiene que
     * contener nada más elementos que implementan la interfaz {@link
     * Comparable}, y se da por hecho que está ordenada.
     * @param <T> tipo del que puede ser la lista.
     * @param lista la lista donde se buscará.
     * @param elemento el elemento a buscar.
     * @return <code>true</code> si el elemento está contenido en la lista,
     *         <code>false</code> en otro caso.
     */
    public static <T extends Comparable<T>>
    boolean busquedaLineal(Lista<T> lista, T elemento) {
        return lista.busquedaLineal(elemento, (a, b) -> a.compareTo(b));
    }

     private Nodo buscaNodo(T elemento){
	Nodo aux = cabeza;
	while(aux != null){
	    if (aux.elemento.equals(elemento)){
		return aux;
	    }
	    aux = aux.siguiente;
	}
	return null;
    }
}
