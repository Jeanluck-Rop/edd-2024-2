package mx.unam.ciencias.edd.proyecto1;

import mx.unam.ciencias.edd.Lista;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 * Class for read lines from standard input or files and creates Line objects.
 */
public class Inread {
    /**
     * Reads lines from standard input or files and creates Line objects.
     * If standard input is used, reads lines from the console.
     * If files are provided, reads lines from each file and creates
     * Line objects from their content.
     * @param inputFile   The list of file paths or standard input flag.
     * @param standardIn  Flag indicating whether standard input is used.
     * @return A list of Line objects created from input sources.
     */
    public static Lista<Line> readIn(Lista<String> ipf, boolean stdi) {
	Lista<Line> ls = new Lista<>();

	if(stdi) {
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	    String l;
	    try {
		//Reads lines from standard input until there are no more lines.
                while((l = br.readLine()) != null) {
                    Line nl = new Line(l);
                    ls.agregaFinal(nl);
                }
            } catch(IOException ioe) {
                ioe.printStackTrace();
	    }   
	} else
	    //Reads input files and creates Line objects from the file content.
            ls = Reader.reader(ipf);
	
        return ls;
    }
}
