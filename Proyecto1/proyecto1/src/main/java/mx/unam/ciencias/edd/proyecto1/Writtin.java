package mx.unam.ciencias.edd.proyecto1;

import mx.unam.ciencias.edd.Lista;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Class handling input/output operations for Line objects.
 */
public class Writtin{

    /**
     * Writes Line objects to a file.
     * @param lines The list of Line objects to write.
     * @param outputFile The path of the output file to write the lines to.
     */
    public static void write(Lista<Line> l, String otpf) {
        try {
            BufferedWriter w = new BufferedWriter(new FileWriter(otpf));
            for (int i = 0; i < l.getLongitud(); i++) {
                w.write(l.get(i).getLine());
                w.newLine();
            }
            w.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }
}
