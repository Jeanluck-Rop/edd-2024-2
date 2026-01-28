package mx.unam.ciencias.edd.proyecto2;

/**
 *
 */
public class SVGCode {

    /**
     *
     */
    private SVGCode() {}

    /**
     * Format svg.
     */
    public static String xml() {
        return "<?xml version='1.0' encoding='UTF-8' ?>\n";
    }

    /**
     * Iniciamoss svg.
     */
    public static String inicioSVG(int w, int h) {
        return String.format("<svg width='%d' height='%d'>\n<g>\n", w, h);
    }

    /**
     * Dibuja un rectangulo.
     */
    public static String dibujaRectangulo(int x1, int y1, int x2, int y2, String borde,
					  String relleno, int font, String colorfont, String e) {
        String svg = String.format("<rect x='%d' y='%d' width='%d' height='%d' stroke='%s' fill='%s' />\n",
				   x1, y1, x2, y2, borde, relleno);
        svg += dibujaContenido((x2 / 2) + x1, (y2 / 2) + y1, font, colorfont, e);
        return svg;
    }

    /**
     * Dibuja una linea.
     */
    public static String dibujaLinea(int x1, int y1, int x2, int y2, String color) {
	String svg = String.format("<line x1='%d' y1='%d' x2='%d' y2='%d' stroke='%s' stroke-width='3' />\n",
				   x1, y1, x1 + x2, y1 + y2, color);
	return svg;
    }

    /**
     * Dibujamos flechas para concatenar nodos en listas.
     */
    public static String dibujaFlecha(int x1, int y1, int x2, int y2, String color) {
	String svg = String.format("<polygon points='%d,%d %d,%d %d,%d' fill='%s' />\n",
				   x1, (y2 / 2) + y1, x1 + x2, y1, x1 + x2, y1 + y2, color);
	return svg;
    }
   
    /**
     * Dibujamos circulos para los vértices de los árboles.
     */
    public static String dibujaCirculo(int x1, int y1, int r, String borde, String fondo,
					     int font, String colorfont, String e) {
	String svg = String.format("<circle cx='%d' cy='%d' r='%d' stroke='%s' stroke-width='3' fill='%s' />\n",
				   x1, y1, r, borde, fondo);
	svg += dibujaContenido(x1, y1, font, colorfont, e);
	return svg;
	}
   
    /**
     * Dibujamos el contenido en las figuras de nuestras estructuras.
     */
    public static String dibujaContenido(int x, int y, int font, String colorfont, String contenido) {
	String svg = String.format("<text x='%d' y='%d' text-anchor='middle' font-family='monospace' font-size='%d' fill='%s'>%s</text>\n", x, y + 8, font, colorfont, contenido);
	return svg;
    }

    /**
     * Dibujamos el contenido en las figuras de nuestras estructuras.
     */
    public static String dibujaIndice(int x, int y, int font, String colorfont, int index) {
	String svg = String.format("<text x='%d' y='%d' text-anchor='middle' font-family='monospace' font-size='%d' fill='%s'>%d</text>\n", x, y + 8, font, colorfont, index);
	return svg;
    }

    /**
     * Terminamos svg.
     */
    public static String finSVG() {
        return "</g>\n</svg>";
    }
}
