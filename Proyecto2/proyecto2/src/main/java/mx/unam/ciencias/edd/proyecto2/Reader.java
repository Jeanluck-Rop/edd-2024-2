package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Lista;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.NumberFormatException;

/**
 * Clase para leer lineas de archivos.
 */
public class Reader {
    
    /**
     *
     */
    public static Lista<Integer> reader(String archive) {
	Lista<Integer> l = new Lista<>();
	try (BufferedReader br = new BufferedReader(new FileReader(archive))) {
	    String s;
	    while ((s = br.readLine()) != null) {
		String[] f = Linea.format(s);
		if (f.length == 0)
		    continue;
		for (String n : f) {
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
	    System.out.println("Error al leer lineas del archivo: " + archive);
	}	
	return (l);
    }
}
