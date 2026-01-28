package mx.unam.ciencias.edd.proyecto1;

import java.text.Normalizer;

/**
 * Class for representing a line of text (normalizing it)
 * and provide methods for handling it.
 */
public class Line {
    // The original readed line of text.
    private String l; 
    // The cleaned and formatted version of the line.
    private String cl; 

    /**
     * Constructor that initializes a Line object with the given line of text.
     * @param line The original line of text to be stored.
     */
    public Line(String l) {
	this.l = l;
	this.cl = format();
    }
    
    public String getLine() {
	return l;
    }
    
    public String getCleanedLine() {
	return cl;
    }
    
    /**
       * Formats the line by removing diacritics, converting to
       * lowercase, and removing non-alphabetic characters.
       * @return The cleaned and formatted line.
       */
    public String format() {
	String cl = Normalizer.normalize(l, Normalizer.Form.NFD);
	cl = cl.toLowerCase().replaceAll("[^a-z]", "");
	return cl;
    }
}
