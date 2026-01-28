package mx.unam.ciencias.edd.proyecto1;

import mx.unam.ciencias.edd.Lista;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Class to read lines from a list of file paths.
 */
public class Reader {
    
    /**
     * Reads lines from files and returns a sorted list.
     * @param args The list of file paths.
     * @return A sorted list of lines from the input files.
     */
    public static Lista<Line> reader(Lista<String> args) {
	Lista<Line> ls = new Lista<>();
	// For each used to iterate through each file path provided.
	for (String arg : args) {
	    try (BufferedReader br = new BufferedReader(new FileReader(arg))) {
		String l;
		while ((l = br.readLine()) != null) {
		    Line nl = new Line(l);
		    ls.agregaFinal(nl);
		}
	    } catch (IOException ioe) {
		ioe.printStackTrace();
		return null;
	    }
	}

	return Sorting.sort(ls);
    }
}
