package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Lista;

/**
 * Clase para dar formato a las lineas y poder obtener la estructura y elementos.
 */
public class Linea {
    
    /**
     *
     */
    public static String[] format(String line) {	
	line = line.trim();
	if(line == null || line.startsWith("#") || line.equals(""))
            return new String[0];
	return line.split("\\s+");
    }
}
