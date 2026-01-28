package mx.unam.ciencias.edd.proyecto1;

import mx.unam.ciencias.edd.Lista;

/**
 * Proyecto 1: Lexicographic sorter.
 * Main class in charge of reading provided arguments and using the
 * corresponding methods, including handling shell flags
 * for java -jar execution.
 **/
public class Proyecto1 {
    
    /**
     * Main method to execute the sorting functionality
     * based on provided arguments.
     * @param args Command line arguments.
     **/
    public static void main(String[] args) {
	boolean rev = false; // Flag to indicate reverse sorting.
	boolean stdin = false; // Flag to indicate standard input.
        String otpf = null; // Path for the output file.
	Lista<String> ipf = new Lista<>(); // List of input files.
	
	// Check if there are no command line arguments.
        if(args.length == 0)
	    stdin = true;
	else {
	    for(int i = 0; i < args.length; i++) {
		if(args[i].equals("-r"))
		    rev = true;
		else if(args[i].equals("-o")) {
		    if(i + 1 < args.length) {
			otpf = args[i + 1];
			i++;
		    } 
		} else
		    ipf.agregaFinal(args[i]);
	    }
	}
	
	// List were we're going to store lines of text.
	Lista<Line> l = new Lista<>();	
	// Check if no input files were provided.
	l = (ipf.getLongitud() == 0) ?
	    Inread.readIn(ipf, stdin) : Inread.readIn(ipf, false);
	// Checking if flag -r is provided in terminal.
	l = (rev) ? Sorting.sortRev(l) : Sorting.sort(l);
	
	/* If an output file is specified, write lines to it;
	 * otherwise, print to standard output. */
	if(otpf != null)
	    Writtin.write(l, otpf);
	else
	    for(int k = 0; k < l.getLongitud(); k++)
		System.out.println(l.get(k).getLine());
    }
}
