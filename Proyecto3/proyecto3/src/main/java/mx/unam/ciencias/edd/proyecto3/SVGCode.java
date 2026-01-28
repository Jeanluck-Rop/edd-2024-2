package mx.unam.ciencias.edd.proyecto3;

/**
 * Clase para escrbir las lineas de nuestro arhicvo SVG.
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
    public static String dibujaRectangulo(int x1, int y1, int x2, int y2, String borde, String relleno) {
        String svg = String.format("<rect x='%d' y='%d' width='%d' height='%d' stroke='%s' fill='%s' />\n",
				   x1, y1, x2, y2, borde, relleno);
        return svg;
    }

    /**
     * Dibuja una linea.
     */
    public static String dibujaLinea(int x1, int y1, int x2, int y2, String color) {
	String svg = String.format("<line x1='%d' y1='%d' x2='%d' y2='%d' stroke='%s' stroke-width='3' />\n",
				   x1, y1, x2, y2, color);
	return svg;
    }

    /**
     * Terminamos svg.
     */
    public static String finSVG() {
        return "</g>\n</svg>";
    }
}
