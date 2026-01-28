package mx.unam.ciencias.edd.proyecto3;

import java.util.Random;
import java.io.IOException;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;

/**
 * Clase para crear y leer los archivos laberinto.
 */
public class Archivo {
     
    /**
     * 
     */
    public static void generarLaberinto(String[] args) throws IOException {
        int width = 0, height = 0;
	boolean isH = false, isW = false;
        long seed = System.currentTimeMillis();
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
	    case "-s":
		if (i + 1 < args.length) {
		    try {
			seed = Long.parseLong(args[++i]);
		    } catch (NumberFormatException nfe) {
			System.out.println("Error - #04: Debe proporcionar un valor después del comando '-s'.");
		    }
		} else {
		    System.out.println("Error - #04: Debe proporcionar un valor después del comando '-s'.");
		    return;
		}
		break;
	    case "-w":
		if (i + 1 < args.length) {
		    try {
			width = Integer.parseInt(args[++i]);
		    } catch (NumberFormatException nfe) {
			System.out.println("Error - #04: Debe proporcionar un valor después del comando '-w'.");
		    }
		} else {
		    System.out.println("Error - #04: Debe proporcionar un valor después del comando '-w'.");
		    return;
		}
		isW = true;
		break;
	    case "-h":
		if (i + 1 < args.length) {
		    try {
			height = Integer.parseInt(args[++i]);
		    } catch (NumberFormatException nfe) {
			System.out.println("Error - #04: Debe proporcionar un valor después del comando '-h'.");
		    }
		} else {
		    System.out.println("Error - #04: Debe proporcionar un valor después del comando '-h'.");
		    return;
		}
		isH = true;
		break;
	    }
        }
	if (!isW || !isH) {
	    System.out.println("Error - #05: Los parametros '-w' y '-h' son obligatorios.");
            return;
	}
	if (width < 2 || height < 2) {
            System.out.println("Error - #06: Las dimensiones del laberinto no son correctas, el tamaño mínimo es 2 x 2.");
            return;
        }
        Laberinto laberinto = new Laberinto(height, width, seed);
        laberinto.generaLaberinto();
        laberinto.escribeLaberinto(new BufferedOutputStream(System.out));
    }

    /**
     *
     */
    public static void leerLaberinto() throws IOException {
        BufferedInputStream in = new BufferedInputStream(System.in);
        Laberinto laberinto = new Laberinto(in);
	try{
	    Resuelve.resolverLaberinto(laberinto);
	} catch (Exception e){
	    throw new IOException(e.getMessage());
	}
	System.out.println(laberinto.toSvg());
    }
}
