package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Pila;
import mx.unam.ciencias.edd.Lista;
import mx.unam.ciencias.edd.ArbolBinario;
import mx.unam.ciencias.edd.VerticeArbolBinario;

/**
 * Clase para dibujar todas las estructuras de datos que extienden de ArbolBinario y subsecuentes.
 */
public class GraphicArboles<T> extends GraphicMain<T> {

    /* */
    ArbolBinario<T> arbol;
    
    /**
     * 
     */
    public GraphicArboles(ArbolBinario<T> arbol) {
        this.arbol = arbol;
    }

    /**
     * Dibujamos los arboles.
     * No logre conectar con exito las aristas con los vertices, merezco sus mejores insultos.
     */
    public String dibujaArbol() {
        String vertex = "";
        String edges = "";
        int radio = radioVertices();
        int alturaSVG = arbol.altura() * (ejeY + (radio * 2)) + (radio * 2) + (freeSpace * 2);
        int anchoSVG = freeSpace;
        int h = (radio * 2) + ejeY;
	int w = (radio * 2) + ejeX;
	int distancia = 3;
	int i = 0;
        Pila<VerticeArbolBinario<T>> vertices = new Pila<>();
        Pila<Integer> niveles = new Pila<>();
        VerticeArbolBinario<T> v = (arbol == null ? null : arbol.raiz());
        meteIzq(vertices, v, niveles, 0);
        while (!vertices.esVacia()) {
            v = vertices.saca();
            int lvl = niveles.saca();
	    int x = anchoSVG + radio;
            int y = freeSpace + lvl * h + radio;
	    vertex += dibujaVertice(v, x, y, radio);
	    anchoSVG += w;
	    //Perdone la atrocidad de codigo...
            if (v.hayDerecho()) {
		meteIzq(vertices, v.derecho(), niveles, lvl + 1);
		if (izq(v) && der(v.padre())) {
		    int x2 = ((anchoSVG) / distancia);
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		} else if (der(v)){
		    int x2 = (anchoSVG / (distancia - i)) / 4;
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		} else {
		    int x2 = (anchoSVG + radio) / 2;
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		}
	    }
	    if (v.hayIzquierdo()) {
		if (izq(v) && der(v.padre())) {
		    int x2 = - ((anchoSVG) / distancia);
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		} else if (der(v)){
		    int x2 = - (anchoSVG / (distancia - i)) / 2;
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		} else {
		    int x2 = - (anchoSVG + radio) / 2;
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		}
	    }
	    distancia++;
	    i++;
        }
     	String codigoSVG = SVGCode.xml() +
	                   SVGCode.inicioSVG(anchoSVG + freeSpace, alturaSVG) +
	                   edges +
	                   vertex +
	                   SVGCode.finSVG();
        return codigoSVG;
    }

    /**
     * Me parecio mas comodo graficas los monticulos de esta forma para dibujar mejor el arreglo de los
     * monticulos.
     */
    public String dibujaCom() {
        String vertex = "";
        String edges = "";
        int radio = radioVertices();
        int alturaArbol = arbol.altura() * (ejeY + (radio * 2)) + (radio * 2) + (freeSpace * 2);
        int anchoArbol = freeSpace;
        int h = (radio * 2) + ejeY;
	int w = (radio * 2) + ejeX;
	int distancia = 3;
	int i = 0;
        Pila<VerticeArbolBinario<T>> vertices = new Pila<>();
        Pila<Integer> niveles = new Pila<>();
        VerticeArbolBinario<T> v = (arbol == null ? null : arbol.raiz());
        meteIzq(vertices, v, niveles, 0);
        while (!vertices.esVacia()) {
            v = vertices.saca();
            int lvl = niveles.saca();
	    int x = anchoArbol + radio;
            int y = freeSpace + lvl * h + radio;
	    vertex += dibujaVertice(v, x, y, radio);
	    anchoArbol += w;
	    //La misma aberracion y ofensa que es el arte de programar...
	    if (v.hayDerecho()) {
		meteIzq(vertices, v.derecho(), niveles, lvl + 1);
		if (izq(v) && der(v.padre())) {
		    int x2 = ((anchoArbol) / distancia);
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		} else if (der(v)){
		    int x2 = (anchoArbol / (distancia - i)) / 4;
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		} else {
		    int x2 = (anchoArbol + radio) / 2;
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		}
	    }
	    if (v.hayIzquierdo()) {
	        if (izq(v) && der(v.padre())) {
		    int x2 = - ((anchoArbol) / distancia);
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		} else if (der(v)){
		    int x2 = - (anchoArbol / (distancia - i)) / 2;
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		} else {
		    int x2 = - (anchoArbol + radio) / 2;
		    int y2 = (lvl + 1 * h);
		    edges += SVGCode.dibujaLinea(x, y, x2, y2, "blue");
		}
	    }
	    distancia++;
	    i++;
        }
	int x = alturaArbol + 25;
        GraphicMonticuloMinimo.alturaArbol(x);
     	String codigoSVG = SVGCode.xml() +
	                   SVGCode.inicioSVG(anchoArbol + freeSpace,
			   alturaArbol + heightNodo + (4 * freeSpace)) +
	                   edges +
	                   vertex;
	return codigoSVG;
    }

    
    /**
     * 
     */
    public boolean izq(VerticeArbolBinario<T> v) {
        if (v == arbol.raiz())
            return false;
        if (!v.padre().hayIzquierdo())
            return false;
        return v.padre().izquierdo() == v;
    }

    /**
     *
     */
    public boolean der(VerticeArbolBinario<T> v) {
        if (v == arbol.raiz())
            return false;
        if (!v.padre().hayDerecho())
            return false;
        return v.padre().derecho() == v;
    }

    /**
     *
     */
    public boolean root(VerticeArbolBinario<T> v) {
        return v == arbol.raiz();}
    
    
    /**
     *
     */
    private void meteIzq(Pila<VerticeArbolBinario<T>> vertices, VerticeArbolBinario<T> v,
			 Pila<Integer> niveles, int n) {
        if (v == null)
            return;
        VerticeArbolBinario<T> u = v;
        int m = n;
        vertices.mete(u);
	niveles.mete(m);
        while (u.hayIzquierdo()) {
            u = u.izquierdo();
            vertices.mete(u);
            niveles.mete(++m);
        }
    }

    /**
     * 
     */
    public String dibujaVertice(VerticeArbolBinario<T> v, int x, int y, int radio) {
        return SVGCode.dibujaCirculo(x, y, radio, "blue", "white", numbSize + 2, "blue", v.get().toString());
    }
}
