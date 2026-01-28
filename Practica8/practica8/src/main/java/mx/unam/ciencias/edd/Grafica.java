package mx.unam.ciencias.edd;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Clase para gráficas. Una gráfica es un conjunto de vértices y aristas, tales
 * que las aristas son un subconjunto del producto cruz de los vértices.
 */
public class Grafica<T> implements Coleccion<T> {

    /* Clase interna privada para iteradores. */
    private class Iterador implements Iterator<T> {

        /* Iterador auxiliar. */
        private Iterator<Vertice> iterador;

        /* Construye un nuevo iterador, auxiliándose de la lista de vértices. */
        public Iterador() {
            // Aquí va su código.
	    iterador = vertices.iterator();
        }

        /* Nos dice si hay un siguiente elemento. */
        @Override public boolean hasNext() {
            // Aquí va su código.
	    return iterador.hasNext();
        }

        /* Regresa el siguiente elemento. */
        @Override public T next() {
            // Aquí va su código.
	    return iterador.next().elemento;
        }
    }

    /* Clase interna privada para vértices. */
    private class Vertice implements VerticeGrafica<T>,
                          ComparableIndexable<Vertice> {

        /* El elemento del vértice. */
        private T elemento;
        /* El color del vértice. */
        private Color color;
        /* La distancia del vértice. */
        private double distancia;
        /* El índice del vértice. */
        private int indice;
        /* La lista de vecinos del vértice. */
        private Lista<Vecino> vecinos;

        /* Crea un nuevo vértice a partir de un elemento. */
        public Vertice(T elemento) {
            // Aquí va su código.
	    this.elemento = elemento;
            this.color = Color.NINGUNO;
            this.vecinos = new Lista<>();
        }

        /* Regresa el elemento del vértice. */
        @Override public T get() {
            // Aquí va su código.
	    return elemento;
        }

        /* Regresa el grado del vértice. */
        @Override public int getGrado() {
            // Aquí va su código.
	    return vecinos.getLongitud();
        }

        /* Regresa el color del vértice. */
        @Override public Color getColor() {
            // Aquí va su código.
	    return color;
        }

        /* Regresa un iterable para los vecinos. */
        @Override public Iterable<? extends VerticeGrafica<T>> vecinos() {
            // Aquí va su código.
	    return vecinos;
        }

        /* Define el índice del vértice. */
        @Override public void setIndice(int indice) {
            // Aquí va su código.
	    this.indice = indice;
        }

        /* Regresa el índice del vértice. */
        @Override public int getIndice() {
            // Aquí va su código.
	    return indice;
        }

        /* Compara dos vértices por distancia. */
        @Override public int compareTo(Vertice vertice) {
            // Aquí va su código.
	    return Double.compare(distancia, vertice.distancia);
        }
    }

    /* Clase interna privada para vértices vecinos. */
    private class Vecino implements VerticeGrafica<T> {

        /* El vértice vecino. */
        public Vertice vecino;
        /* El peso de la arista conectando al vértice con su vértice vecino. */
        public double peso;

        /* Construye un nuevo vecino con el vértice recibido como vecino y el
         * peso especificado. */
        public Vecino(Vertice vecino, double peso) {
            // Aquí va su código.
	    this.vecino = vecino;
	    this.peso = peso;
        }

        /* Regresa el elemento del vecino. */
        @Override public T get() {
            // Aquí va su código.
	    return vecino.elemento;
        }

        /* Regresa el grado del vecino. */
        @Override public int getGrado() {
            // Aquí va su código.
	    return vecino.getGrado();
        }

        /* Regresa el color del vecino. */
        @Override public Color getColor() {
            // Aquí va su código.
	    return vecino.color;
        }

        /* Regresa un iterable para los vecinos del vecino. */
        @Override public Iterable<? extends VerticeGrafica<T>> vecinos() {
            // Aquí va su código.
	    return vecino.vecinos;
        }
    }

    /* Interface para poder usar lambdas al buscar el elemento que sigue al
     * reconstruir un camino. */
    @FunctionalInterface
    private interface BuscadorCamino<T> {
        /* Regresa true si el vértice se sigue del vecino. */
        public boolean seSiguen(Grafica<T>.Vertice v, Grafica<T>.Vecino a);
    }

    /* Vértices. */
    private Lista<Vertice> vertices;
    /* Número de aristas. */
    private int aristas;

    /**
     * Constructor único.
     */
    public Grafica() {
        // Aquí va su código.
	vertices = new Lista<>();
    }

    /**
     * Regresa el número de elementos en la gráfica. El número de elementos es
     * igual al número de vértices.
     * @return el número de elementos en la gráfica.
     */
    @Override public int getElementos() {
        // Aquí va su código.
	return vertices.getLongitud();
    }

    /**
     * Regresa el número de aristas.
     * @return el número de aristas.
     */
    public int getAristas() {
        // Aquí va su código.
	return aristas;
    }

    /**
     * Agrega un nuevo elemento a la gráfica.
     * @param elemento el elemento a agregar.
     * @throws IllegalArgumentException si el elemento ya había sido agregado a
     *         la gráfica.
     */
    @Override public void agrega(T elemento) {
        // Aquí va su código.
	if (elemento == null)
            throw new IllegalArgumentException("No hay elemento.");
	else if (contiene(elemento))
            throw new IllegalArgumentException("El elemento ya se está en la gráfica.");
        Vertice v = new Vertice(elemento);
        vertices.agrega(v);
    }

    /**
     * Conecta dos elementos de la gráfica. Los elementos deben estar en la
     * gráfica. El peso de la arista que conecte a los elementos será 1.
     * @param a el primer elemento a conectar.
     * @param b el segundo elemento a conectar.
     * @throws NoSuchElementException si a o b no son elementos de la gráfica.
     * @throws IllegalArgumentException si a o b ya están conectados, o si a es
     *         igual a b.
     */
    public void conecta(T a, T b) {
        // Aquí va su código.
	conecta (a, b, 1);
    }

    /**
     * Conecta dos elementos de la gráfica. Los elementos deben estar en la
     * gráfica.
     * @param a el primer elemento a conectar.
     * @param b el segundo elemento a conectar.
     * @param peso el peso de la nueva vecino.
     * @throws NoSuchElementException si a o b no son elementos de la gráfica.
     * @throws IllegalArgumentException si a o b ya están conectados, si a es
     *         igual a b, o si el peso es no positivo.
     */
    public void conecta(T a, T b, double peso) {
        // Aquí va su código.
	if(a.equals(b))
	    throw new IllegalArgumentException("Son los mismos elementos.");
	if (sonVecinos(a, b))
            throw new IllegalArgumentException("Los elementos ya son vecinos.");
	if (peso <= 0)
            throw new IllegalArgumentException("El peso no es válido.");	
	Vertice v = (Vertice)vertice(a);
        Vertice u = (Vertice)vertice(b);
        v.vecinos.agrega(new Vecino(u, peso));
        u.vecinos.agrega(new Vecino(v, peso));
        aristas++;
    }

    /**
     * Desconecta dos elementos de la gráfica. Los elementos deben estar en la
     * gráfica y estar conectados entre ellos.
     * @param a el primer elemento a desconectar.
     * @param b el segundo elemento a desconectar.
     * @throws NoSuchElementException si a o b no son elementos de la gráfica.
     * @throws IllegalArgumentException si a o b no están conectados.
     */
    public void desconecta(T a, T b) {
        // Aquí va su código.
	if (!sonVecinos(a, b))
            throw new IllegalArgumentException("Los elementos no están conectados.");
	if (a.equals(b))
	    throw new IllegalArgumentException("Son los mismos elementos.");	
	Vertice v = (Vertice)vertice(a);
        Vertice u = (Vertice)vertice(b);
	for (Vecino chisme1 : v.vecinos)
            if (chisme1.vecino.elemento.equals(u.elemento))
                v.vecinos.elimina(chisme1);
        for (Vecino chisme2 : u.vecinos)
            if (chisme2.vecino.elemento.equals(v.elemento))
                u.vecinos.elimina(chisme2);
        aristas--;
    }

    /**
     * Nos dice si el elemento está contenido en la gráfica.
     * @return <code>true</code> si el elemento está contenido en la gráfica,
     *         <code>false</code> en otro caso.
     */
    @Override public boolean contiene(T elemento) {
        // Aquí va su código.
	for (Vertice v : vertices)
            if (v.elemento.equals(elemento))
                return true;
        return false;
    }

    /**
     * Elimina un elemento de la gráfica. El elemento tiene que estar contenido
     * en la gráfica.
     * @param elemento el elemento a eliminar.
     * @throws NoSuchElementException si el elemento no está contenido en la
     *         gráfica.
     */
    @Override public void elimina(T elemento) {
        // Aquí va su código.
	if (!contiene(elemento))
	    throw new NoSuchElementException("No existe el elemento.");
       	Vertice v = (Vertice)vertice(elemento);
	for (Vecino chismoso : v.vecinos)
	    desconecta(chismoso.vecino.elemento, v.elemento);
	vertices.elimina(v);
    }

    /**
     * Nos dice si dos elementos de la gráfica están conectados. Los elementos
     * deben estar en la gráfica.
     * @param a el primer elemento.
     * @param b el segundo elemento.
     * @return <code>true</code> si a y b son vecinos, <code>false</code> en otro caso.
     * @throws NoSuchElementException si a o b no son elementos de la gráfica.
     */
    public boolean sonVecinos(T a, T b) {
        // Aquí va su código.
	if(!contiene(a) || !contiene(b))
	    throw new NoSuchElementException("Uno o ningún elemento está en la gráfica.");
	Vertice v = (Vertice)vertice(a);
        Vertice u = (Vertice)vertice(b);
	for (Vecino chismoso : v.vecinos)
            if (chismoso.vecino.elemento.equals(u.elemento))
                return true;
        return false;
    }

    /**
     * Regresa el peso de la arista que comparten los vértices que contienen a
     * los elementos recibidos.
     * @param a el primer elemento.
     * @param b el segundo elemento.
     * @return el peso de la arista que comparten los vértices que contienen a
     *         los elementos recibidos.
     * @throws NoSuchElementException si a o b no son elementos de la gráfica.
     * @throws IllegalArgumentException si a o b no están conectados.
     */
    public double getPeso(T a, T b) {
        // Aquí va su código.
	if(!contiene(a) || !contiene(b))
	    throw new NoSuchElementException("Uno o ningún elemento está en la gráfica.");
	Vertice v = (Vertice)vertice(a);
        for (Vecino chismoso : v.vecinos)
            if (chismoso.vecino.elemento.equals(b))
                return chismoso.peso;
	throw new IllegalArgumentException("Los elementos no están conectados.");
    }

    /**
     * Define el peso de la arista que comparten los vértices que contienen a
     * los elementos recibidos.
     * @param a el primer elemento.
     * @param b el segundo elemento.
     * @param peso el nuevo peso de la arista que comparten los vértices que
     *        contienen a los elementos recibidos.
     * @throws NoSuchElementException si a o b no son elementos de la gráfica.
     * @throws IllegalArgumentException si a o b no están conectados, o si peso
     *         es menor o igual que cero.
     */
    public void setPeso(T a, T b, double peso) {
        // Aquí va su código.
        if (peso <= 0)
            throw new IllegalArgumentException("El peso no es válido.");
        if (!sonVecinos(a, b))
            throw new IllegalArgumentException("Los vértices no son vecinos.");

	Vertice v = (Vertice)vertice(a);
        Vertice u = (Vertice)vertice(b);
	for (Vecino chisme1 : v.vecinos)
            if (chisme1.vecino.equals(u)) {
                chisme1.peso = peso;
                break;
            }
        for (Vecino chisme2 : u.vecinos)
            if (chisme2.vecino.equals(v)) {
                chisme2.peso = peso;
                break;
            }
    }

    /**
     * Regresa el vértice correspondiente el elemento recibido.
     * @param elemento el elemento del que queremos el vértice.
     * @throws NoSuchElementException si elemento no es elemento de la gráfica.
     * @return el vértice correspondiente el elemento recibido.
     */
    public VerticeGrafica<T> vertice(T elemento) {
        // Aquí va su código.
	for (Vertice v : vertices)
            if (v.elemento.equals(elemento))
                return v;
        throw new NoSuchElementException("El elemento no está en la gráfica.");
    }

    /**
     * Define el color del vértice recibido.
     * @param vertice el vértice al que queremos definirle el color.
     * @param color el nuevo color del vértice.
     * @throws IllegalArgumentException si el vértice no es válido.
     */
    public void setColor(VerticeGrafica<T> vertice, Color color) {
        // Aquí va su código.
	if (vertice == null || (vertice.getClass() != Vertice.class &&
				vertice.getClass() != Vecino.class))
	    throw new IllegalArgumentException("Vértice inválido");
	if (vertice.getClass() == Vertice.class) {
	    Vertice v = (Vertice)vertice;
	    v.color = color;
	}
	if (vertice.getClass() == Vecino.class) {
	    Vecino v = (Vecino)vertice;
	    v.vecino.color = color;
	}       
    }
    
    /**
     * Nos dice si la gráfica es conexa.
     * @return <code>true</code> si la gráfica es conexa, <code>false</code> en
     *         otro caso.
     */
    public boolean esConexa() {
        // Aquí va su código.
	maraton(vertices.getPrimero().elemento, g -> {}, new Pila<Vertice>());
	for (Vertice v : vertices)
            if (v.color == Color.ROJO)
                return false;
        return true;
    }

    /**
     * Realiza la acción recibida en cada uno de los vértices de la gráfica, en
     * el orden en que fueron agregados.
     * @param accion la acción a realizar.
     */
    public void paraCadaVertice(AccionVerticeGrafica<T> accion) {
        // Aquí va su código.
	for (Vertice v : vertices)
            accion.actua(v);
    }

    /**
     * Realiza la acción recibida en todos los vértices de la gráfica, en el
     * orden determinado por BFS, comenzando por el vértice correspondiente al
     * elemento recibido. Al terminar el método, todos los vértices tendrán
     * color {@link Color#NINGUNO}.
     * @param elemento el elemento sobre cuyo vértice queremos comenzar el
     *        recorrido.
     * @param accion la acción a realizar.
     * @throws NoSuchElementException si el elemento no está en la gráfica.
     */
    public void bfs(T elemento, AccionVerticeGrafica<T> accion) {
        // Aquí va su código.
	maraton(elemento, accion, new Cola<Vertice>());
        paraCadaVertice((v) -> setColor(v, Color.NINGUNO));
    }

    /**
     * Realiza la acción recibida en todos los vértices de la gráfica, en el
     * orden determinado por DFS, comenzando por el vértice correspondiente al
     * elemento recibido. Al terminar el método, todos los vértices tendrán
     * color {@link Color#NINGUNO}.
     * @param elemento el elemento sobre cuyo vértice queremos comenzar el
     *        recorrido.
     * @param accion la acción a realizar.
     * @throws NoSuchElementException si el elemento no está en la gráfica.
     */
    public void dfs(T elemento, AccionVerticeGrafica<T> accion) {
        // Aquí va su código.
	maraton(elemento, accion, new Pila<Vertice>());
        paraCadaVertice((v) -> setColor(v, Color.NINGUNO));
    }

    /**
     * Nos dice si la gráfica es vacía.
     * @return <code>true</code> si la gráfica es vacía, <code>false</code> en
     *         otro caso.
     */
    @Override public boolean esVacia() {
        // Aquí va su código.
	return vertices.esVacia();
    }

    /**
     * Limpia la gráfica de vértices y aristas, dejándola vacía.
     */
    @Override public void limpia() {
        // Aquí va su código.
	vertices.limpia();
	aristas = 0;
    }

    /**
     * Regresa una representación en cadena de la gráfica.
     * @return una representación en cadena de la gráfica.
     */
    @Override public String toString() {
        // Aquí va su código.
	StringBuffer sb = new StringBuffer();
	sb.append("{");
	for (Vertice v : vertices)
            sb.append(v.elemento).append(", ");
	sb.append("}, {");
        Lista<T> asimetrica = new Lista<>();
        for (Vertice u : vertices) {
            for (Vecino chismoso : u.vecinos)
                if (!asimetrica.contiene(chismoso.vecino.elemento))
		    sb.append("(").append(u.elemento).append(", ").append(chismoso.vecino.elemento).append("), ");
	    asimetrica.agrega(u.elemento);
        }
	sb.append("}");
	return sb.toString();
    }

    /**
     * Nos dice si la gráfica es igual al objeto recibido.
     * @param objeto el objeto con el que hay que comparar.
     * @return <code>true</code> si la gráfica es igual al objeto recibido;
     *         <code>false</code> en otro caso.
     */
    @Override public boolean equals(Object objeto) {
        if (objeto == null || getClass() != objeto.getClass())
            return false;
        @SuppressWarnings("unchecked") Grafica<T> grafica = (Grafica<T>)objeto;
        // Aquí va su código.
	if (getAristas() != grafica.getAristas() || getElementos() != grafica.getElementos())
            return false;
	for (Vertice v : vertices) {
	    Vertice u = (Vertice)grafica.vertice(v.elemento);
	    boolean siEsta = false; 
	    if (!grafica.contiene(v.elemento))
                return false;
	    if (v.vecinos.getLongitud() != u.vecinos.getLongitud())
                return false;
            for (Vecino chisme1 : v.vecinos) {
		for (Vecino chisme2 : u.vecinos)
                    if (chisme1.vecino.elemento.equals(chisme2.vecino.elemento)) {
                        siEsta = true;
                        break;
                    }
                if (!siEsta)
                    return false;
            }
        }
        return true;
    }

    /**
     * Regresa un iterador para iterar la gráfica. La gráfica se itera en el
     * orden en que fueron agregados sus elementos.
     * @return un iterador para iterar la gráfica.
     */
    @Override public Iterator<T> iterator() {
        return new Iterador();
    }

    /**
     * Calcula una trayectoria de distancia mínima entre dos vértices.
     * @param origen el vértice de origen.
     * @param destino el vértice de destino.
     * @return Una lista con vértices de la gráfica, tal que forman una
     *         trayectoria de distancia mínima entre los vértices <code>a</code> y
     *         <code>b</code>. Si los elementos se encuentran en componentes conexos
     *         distintos, el algoritmo regresa una lista vacía.
     * @throws NoSuchElementException si alguno de los dos elementos no está en
     *         la gráfica.
     */
    public Lista<VerticeGrafica<T>> trayectoriaMinima(T origen, T destino) {
        // Aquí va su código.
	if (!contiene(origen) || !contiene(destino))
            throw new NoSuchElementException("Elementos no incluidos  en la gráfica.");
	for (Vertice v : vertices)
            v.distancia = Double.MAX_VALUE;
        Vertice s = (Vertice)vertice(origen);
        s.distancia = 0;
	Vertice t = (Vertice)vertice(destino);
        if (origen.equals(destino)) {
            Lista<VerticeGrafica<T>> tray = new Lista<>();
            tray.agrega(s);
            return tray;
        }
	Cola<Vertice> c = new Cola<>();
        c.mete(s);
        while (!c.esVacia()) {
            s = c.saca();
            for (Vecino chismoso : s.vecinos)
                if (chismoso.vecino.distancia == Double.MAX_VALUE) {
                    chismoso.vecino.distancia = s.distancia + 1;
                    c.mete(chismoso.vecino);
                }
        }
        return reconstruyeCamino((u, chismoso) ->
				 chismoso.vecino.distancia == u.distancia - 1, t);
    }

    /**
     * Calcula la ruta de peso mínimo entre el elemento de origen y el elemento
     * de destino.
     * @param origen el vértice origen.
     * @param destino el vértice destino.
     * @return una trayectoria de peso mínimo entre el vértice <code>origen</code> y
     *         el vértice <code>destino</code>. Si los vértices están en componentes
     *         conexas distintas, regresa una lista vacía.
     * @throws NoSuchElementException si alguno de los dos elementos no está en
     *         la gráfica.
     */
    public Lista<VerticeGrafica<T>> dijkstra(T origen, T destino) {
        // Aquí va su código.
	if (!contiene(origen) || !contiene(destino))
            throw new NoSuchElementException("Elementos no incluidos  en la gráfica.");
	for (Vertice v : vertices)
	    v.distancia = Double.MAX_VALUE;
	Vertice s = (Vertice)vertice(origen);
	s.distancia = 0;
	Vertice t = (Vertice)vertice(destino);
        MonticuloDijkstra<Vertice> dijkstra;
        int n = vertices.getElementos();
	if (aristas > ((n * (n - 1)) / 2) - n)
            dijkstra = new MonticuloArreglo<>(vertices);
        else
            dijkstra = new MonticuloMinimo<>(vertices);
        while (!dijkstra.esVacia()) {
            Vertice u = dijkstra.elimina();
            for (Vecino chismoso : u.vecinos)
                if (chismoso.vecino.distancia > u.distancia + chismoso.peso) {
                    chismoso.vecino.distancia = u.distancia + chismoso.peso;
                    dijkstra.reordena(chismoso.vecino);
                }
        }
        return reconstruyeCamino
	    ((v, chismoso) -> chismoso.vecino.distancia + chismoso.peso == v.distancia, t);
    }

    /**
     *
     *
    private void desconecta(Vertice v, Vertice b) {
        v.vecinos.elimina(b);
        b.vecinos.elimina(v);
        aristas--;
    }*/

    /**
     *
     */
    private void maraton(T e, AccionVerticeGrafica<T> a, MeteSaca<Vertice> m) {
	Vertice v = (Vertice)vertice(e);
	paraCadaVertice((u) -> setColor(u, Color.ROJO));
	v.color = Color.NEGRO;
        m.mete(v);
        while (!m.esVacia()) {
            v = m.saca();
	    a.actua(v);
	    for (Vecino chismoso : v.vecinos)
                if (chismoso.vecino.color == Color.ROJO) {
                    chismoso.vecino.color = Color.NEGRO;
                    m.mete(chismoso.vecino);
                }
        }
    }

    /**
     *
     */
    private Lista<VerticeGrafica<T>> reconstruyeCamino(BuscadorCamino b, Vertice s) {
	Lista<VerticeGrafica<T>> tray = new Lista<>();
        if (s.distancia == Double.MAX_VALUE)
	    return new Lista<VerticeGrafica<T>>();
	tray.agrega(s);
        while (s.distancia != 0) {
            for (Vecino v : s.vecinos) {
                if (b.seSiguen(s, v)) {
                    tray.agrega(v.vecino);
                    s = v.vecino;
                    break;
                }
            }
        }
        return tray.reversa();
    }
}
