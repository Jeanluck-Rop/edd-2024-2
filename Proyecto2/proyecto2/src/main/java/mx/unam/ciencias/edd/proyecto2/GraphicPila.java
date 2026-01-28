package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Lista;

/**
 * Clase para graficar la estructura de datos Pila.
 */
public class GraphicPila<T> extends GraphicMain<T> {

    /* */
    private Lista<T> pila;

    /**
     *
     */
    public GraphicPila(Lista<T> pila) {
        this.pila = pila;
    }

    /**
     * Dibuja la estructura.
     */
    public String dibujaPila() {
        int wNodo = widthNodo();
        String svgPila = "";
        int hNodo = freeSpace + heightNodo * pila.getElementos();
        for (T e : pila) {
            hNodo -= heightNodo;
            svgPila += dibujaNodo(e, freeSpace, hNodo, wNodo, heightNodo);
        }
	int anchoSVG = wNodo + (2 * freeSpace);
	int alturaSVG = pila.getLongitud() * heightNodo + (2 * freeSpace);
        String codigoSVG = SVGCode.xml() +
	                   SVGCode.inicioSVG(anchoSVG, alturaSVG) +
	                   svgPila +
	                   SVGCode.finSVG();
	return codigoSVG;
    }
}
