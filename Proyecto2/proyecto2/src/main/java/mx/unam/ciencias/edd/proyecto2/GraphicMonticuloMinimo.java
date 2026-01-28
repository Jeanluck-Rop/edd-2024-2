package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Coleccion;
import mx.unam.ciencias.edd.MonticuloMinimo;
import mx.unam.ciencias.edd.ArbolBinarioCompleto;

/**
 * Clase para graficar la estructura de datos MonticuloMinimo,
 * en lo personal, me gusto como quedo, a pesar de las aristas...
 */
public class GraphicMonticuloMinimo<T extends Comparable<T>> extends GraphicMain<T> {

    /* */
    ArbolBinarioCompleto<T> monticulo;

    private static int n = 0;
    
    /**
     * 
     */
    public GraphicMonticuloMinimo(Coleccion<T> coleccion) {
        monticulo = new ArbolBinarioCompleto<T>(MonticuloMinimo.heapSort(coleccion));
    }

    /**
     * 
     */
    public String dibujaMonticulo() {
        GraphicArbolCompleto<T> mArbol = new GraphicArbolCompleto<T>(monticulo);
	String svgMm = mArbol.dibujaCom();
	String arr = dibujaArreglo();
	svgMm += arr + SVGCode.finSVG();
        return svgMm;
    }

    /**
     *
     */
    public String dibujaArreglo() {
        String svgMontArrg = "";
        int wNodo = freeSpace;
	int i = 0;
        for (T e : monticulo) {
            svgMontArrg += dibujaNodo(e, wNodo, n + (2 * freeSpace), widthNodo(), heightNodo);
            wNodo += widthNodo();
	    svgMontArrg += SVGCode.dibujaIndice(wNodo - (3 * freeSpace), n + 8, 15, "blue", i);
	    i++;
        }
        return svgMontArrg;
    }

    /**
     *
     */
    public static void alturaArbol(int x) {
	n = x;
    }
}
