package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Color;
import mx.unam.ciencias.edd.ArbolRojinegro;
import mx.unam.ciencias.edd.VerticeArbolBinario;

/**
 * Clase para graficar la estructura de datos ArbolRojinegro, extendemos a ArbolBinarioOrdenado
 * pero agregamos la caracteristica de que los vertices son coloreados de negro o rojo.
 */
public class GraphicArbolRojinegro<T extends Comparable<T>> extends GraphicArbolOrdenado<T> {

    /**
     *
     */
    public GraphicArbolRojinegro(ArbolRojinegro<T> arjn) {
        super(arjn);
    }

    /**
     * Asignamos color a los vertices.
     */
    public String dibujaVertice(VerticeArbolBinario<T> v, int x, int y, int radio) {
        Color color = ((ArbolRojinegro<T>) arbol).getColor(v);
        return SVGCode.dibujaCirculo(x, y, radio, color == Color.ROJO ? "red" : "black",
				     color == Color.ROJO ? "red" : "black", numbSize + 8,
				     color == Color.ROJO ? "white" : "blue", v.get().toString());
    }
}
