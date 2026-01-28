package mx.unam.ciencias.edd.proyecto3;

import java.io.IOException;

/**
 * Práctica 3: Laberintos.
 */
public class Proyecto3 {

    /**
     *
     */
    public static void main(String[] args) {
	try {
            if (args.length > 0) {
                for (String arg : args)
                    if (arg.equals("-g")) {
                        Archivo.generarLaberinto(args);
                        return;
                    }
		System.out.println("Error - #01: Parámetros incorrectos. Para generar un laberinto se debe usar el comando '-g'.");
		System.out.println("Cerrando programa ... \n");
            } else {
                Archivo.leerLaberinto();
		System.exit(0);
	    }
	} catch (IOException e) {
            System.out.println("Error - #02: No se pudo leer el laberinto :(");
	    System.out.println("Cerrando programa ... \n");
        } catch (NumberFormatException e) {
            System.out.println("Error - #03: Parámetros incorrectos, los valores deben ser números enteros.");
	    System.out.println("Cerrando programa ... \n");
        }
    }
}
