package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Grafica;
import mx.unam.ciencias.edd.Lista;
import mx.unam.ciencias.edd.VerticeGrafica;

/**
 * Clase donde se intento dibujar la representacion grafica de la estructura de datos Graficas.
 */
public class GraphicGrafica<T> extends GraphicMain<T> {

    /* */
    private Grafica<T> grafica;
    
    /**
     *
     */  
    public GraphicGrafica(Grafica<T> grafica) {
        this.grafica = grafica;
    }

    /**
     * El horror hecho codigo...
     */
    public String dibujaGrafica() {
        String grafo = "";
	Lista<VerticeGrafica<T>> vertices = new Lista<>();
        grafica.paraCadaVertice((vertice) -> vertices.agrega(vertice));
	int radio = radioVertices();
	int anchoSVG = radio * (grafica.getElementos()) + (4 * freeSpace);
	int numV = grafica.getElementos();
        int angulo = 360 / numV;
        int centroX = anchoSVG / 2;
        int centroY = anchoSVG / 2;
        int i = 0;
	for (VerticeGrafica<T> vertice : vertices) {
            int x1 = (int) (centroX + Math.cos(Math.toRadians(i * angulo)) * (centroX - freeSpace));
            int y1 = (int) (centroY + Math.sin(Math.toRadians(i * angulo)) * (centroY - freeSpace));
            for (VerticeGrafica<T> vecino : vertice.vecinos()) {
                int x2 = (int) (centroX + Math.cos(Math.toRadians(i * angulo)) * (centroX - freeSpace));
                int y2 = (int) (centroY + Math.sin(Math.toRadians(i * angulo)) * (centroY - freeSpace));
                grafo += SVGCode.dibujaLinea(x1, y1, x2, y2, "blue");
            }
            i++;
        }
        i = 0;
	for (VerticeGrafica<T> vertice : vertices) {
            int x = (int) (centroX + Math.cos(Math.toRadians(i * angulo)) * (centroX - freeSpace));
            int y = (int) (centroY + Math.sin(Math.toRadians(i * angulo)) * (centroY - freeSpace));
	    grafo += dibujaVertex(vertice.get(), x, y, radio);
            i++;
        }
	String codigoSVG = SVGCode.xml() +
	    SVGCode.inicioSVG(anchoSVG + (4 * freeSpace), (2 * anchoSVG + 2 * freeSpace)) +
	                   grafo +
	                   SVGCode.finSVG();
        return codigoSVG;
    }

    /**
     *
     */
    public String dibujaVertex(T e, int x1, int y1, int radio) {
        return SVGCode.dibujaCirculo(x1, y1, radio, "blue", "white", numbSize, "blue", e.toString());
    }
}
