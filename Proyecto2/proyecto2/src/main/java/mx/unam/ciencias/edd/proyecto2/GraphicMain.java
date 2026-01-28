package mx.unam.ciencias.edd.proyecto2;

/**
 * Clase Main para mandar llamar metodos especificos de la clase SVGCode y generalizar las dimensiones
 * de las estructuras de datos.
 */
public class GraphicMain<T> {

    /**
     * Variables para generalizar nuestras estructuras graficadas
     */
    public static final int heightNodo = 55;
    public static final int numbSize = 20;
    public static final int freeSpace = 15;
    public static final int digitos = 3;
    public static final int ejeX = 35;
    public static final int ejeY = 55;
    public static final int balance = 20;
    public static final int bSpace = 20;

    /**
     * Obtenemos el ancho de un Nodo.
     */
    public static int widthNodo() {
        return (digitos * numbSize) + (2 * freeSpace);
    }
    
    /**
     * Dibujamos nodos para pilas, colas y listas.
     */
    public String dibujaNodo(T e, int x1, int y1, int x2, int y2) {
        return SVGCode.dibujaRectangulo(x1, y1, x2, y2, "blue", "white", numbSize, "blue", e.toString());
    }
   
    /**
     * Obtenemos el radio de los vertices para los arboles.
     */
    public static int radioVertices() {
	return (int) (Math.ceil((digitos * numbSize) / 2) + freeSpace);
    }
}
