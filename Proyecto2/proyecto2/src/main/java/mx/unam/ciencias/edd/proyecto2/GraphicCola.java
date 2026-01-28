package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Lista;

/**
 * Clase para graficar la estructura de datos Cola.
 */
public class GraphicCola<T> extends GraphicMain<T> {

    /* */
    private Lista<T> cola;

    /**
     *
     */
    public GraphicCola(Lista<T> cola) {
        this.cola = cola;
    }

    /**
     * Dibuja la estructura.
     */
    public String dibujaCola() {
	int hNodo = widthNodo();
	String svgCola = "";
	int wNodo = freeSpace;
	for (T e : cola) {
	    svgCola += dibujaNodo(e, wNodo, freeSpace, heightNodo, hNodo);
	    wNodo += heightNodo;
	}
	int anchoSVG = wNodo + freeSpace; 
	int alturaSVG = hNodo + (2 * freeSpace);
	String codigoSVG = SVGCode.xml() +
	                   SVGCode.inicioSVG(anchoSVG, alturaSVG) +
	                   svgCola +
	                   SVGCode.finSVG();
	return codigoSVG;
    }
}
