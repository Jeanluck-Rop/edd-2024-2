package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Lista;
import java.lang.NumberFormatException;

/**
 * Proyecto 2: graficando estructuras de datos utilizando svg.
 */
public class Proyecto2 {

    /* */
    private static void uso() {
        System.err.println("Comando invalido.\n" +
			   "Uso: java -jar proyecto2.jar <archivo>\n" +
			   "o\n" +
			   "Uso: java -jar proyecto2.jar \n" +
			   "<entrada estándar>");
        System.exit(1);
    }

    /**
     *
     */
    public static void main(String[] args) {
	if(args.length > 1)
	    uso();
	boolean stdin = false;
	String archivo;
	if(args.length == 0) {
	    stdin = true;
	    Lista<Integer> m = Inread.readIn(stdin);
	    String graphic = Estructura.drawGraphic(m);
	    System.out.println(graphic);
	} else {
	    archivo = args[0];
	    Lista<Integer> l = Reader.reader(archivo);
	    String graphic = Estructura.drawGraphic(l);
	    System.out.println(graphic);
	}
    }
}
