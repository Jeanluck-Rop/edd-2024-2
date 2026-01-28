package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.ArbolAVL;
import mx.unam.ciencias.edd.VerticeArbolBinario;

/**
 * Clase para graficar la estructura de datos ArbolAVL, extendemos de ArbolBinarioOrdenado
 * pero agregamos su respectivo balance y altura de cada vertice al lado de estos.
 */
public class GraphicArbolAVL<T extends Comparable<T>> extends GraphicArbolOrdenado<T> {

    /**
     *
     */
    public GraphicArbolAVL(ArbolAVL<T> avl) {
        super(avl);
    }
    
    /**
     * Dibuja el balance y altura del vertice.
     */
    public String dibujaVertice(VerticeArbolBinario<T> v, int x, int y, int radio) {
	StringBuffer svgAVL = new StringBuffer();
	int centro = x;
	String texto = v.toString();
	int i = texto.lastIndexOf(' ');
	String b = String.format("[%s]", texto.substring(i + 1));
	if (root(v)) {
	    centro += - (int) Math.ceil(b.length() / 2) * balance;
	    svgAVL.append(SVGCode.dibujaContenido(centro - 35, y - radio - bSpace + 25, balance, "blue", b));
	    svgAVL.append(SVGCode.dibujaCirculo(x, y, radio, "blue", "white", balance, "blue", v.get().toString()));
	} else {
	    if (der(v))
		centro += (int) Math.ceil(b.length() / 2) * balance;
	    if (izq(v))
		centro += -(int) Math.ceil(b.length() / 2) * balance;
	    svgAVL.append(SVGCode.dibujaContenido(centro, y - radio - bSpace, balance, "blue", b));
	    svgAVL.append(SVGCode.dibujaCirculo(x, y, radio, "blue", "white", balance, "blue", v.get().toString()));
	}
	return svgAVL.toString();
    }
}
