package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.ArbolBinarioOrdenado;

/**
 * Clase para graficar la estructura de datos ArbolBinarioOrdenado.
 */
public class GraphicArbolOrdenado<T extends Comparable<T>> extends GraphicArboles<T> {

    /**
     *
     */
    public GraphicArbolOrdenado(ArbolBinarioOrdenado<T> abo) {
        super(abo);
    }
}
