package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Lista;
import java.util.Iterator;

/**
 * Clase para graficar la estructura de datos Lista.
 */
public class GraphicLista<T> extends GraphicMain<T> {

    /* */
    private Lista<T> lista;

    /**
     *
     */
    public GraphicLista(Lista<T> lista) {
        this.lista = lista;
    }

    /**
     * Dibuja la estructura.
     */
    public String dibujaLista() {
	int coordenada = freeSpace;
        int hNodo = heightNodo;
	int wNodo = widthNodo();
	String svgLista = "";
	Iterator<T> i = lista.iterator();
	while (i.hasNext()) {
	    T e = i.next();
	    svgLista += dibujaNodo(e, coordenada, freeSpace, wNodo, hNodo);
	    if (i.hasNext()) {
                svgLista += SVGCode.dibujaLinea(coordenada + wNodo, freeSpace + (hNodo / 2),
						freeSpace + wNodo, 0, "blue");
		svgLista += SVGCode.dibujaFlecha(coordenada + wNodo, (hNodo / 2) +2,
						 10, (hNodo / 2), "blue");
		svgLista += SVGCode.dibujaFlecha(coordenada + wNodo + (4 * freeSpace), (hNodo / 2) +2,
						 -10, (hNodo / 2), "blue");
	    }
            coordenada += wNodo + (4 * freeSpace);
	}
	int anchoSVG = coordenada + freeSpace;
	int alturaSVG = hNodo + (2 * freeSpace);
	String codigoSVG = SVGCode.xml() +
	                   SVGCode.inicioSVG(anchoSVG, alturaSVG) +
	                   svgLista +
	                   SVGCode.finSVG();
	return codigoSVG;
    } 
}
