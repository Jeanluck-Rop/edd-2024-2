package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Lista;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Clase para leer lineas de la estrada estandar.
 */
public class Inread {
    /**
     *
     */
    public static Lista<Integer> readIn(boolean stdi) {
	Lista<Integer> l = new Lista<>();
	if(stdi) {
	    try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
		String s;
		while ((s = br.readLine()) != null) {
		    String[] nf = Linea.format(s);
		    if (nf.length == 0)
			continue;
		    for (String n : nf) {
			if (Estructura.extraeNombre(n))
			    continue;
			else {
			    try {
				int i = Integer.parseInt(n);
				l.agrega(i);				
			    } catch (NumberFormatException nfe) {
				System.out.println("No se pudo hacer la conversion a entero de:" + n);
			    }
			}
		    }
		}
	    } catch (IOException ioe) {
		System.out.println("Error al leer las lineas de entrada...\n" +
				   "Intentelo de nuevo.");
	    } 
	} else
	    System.err.println("No se especifico un archivo.");
	return l;
    }
}
