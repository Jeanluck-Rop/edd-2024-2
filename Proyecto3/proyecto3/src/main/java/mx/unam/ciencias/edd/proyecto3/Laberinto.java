package mx.unam.ciencias.edd.proyecto3;

import java.util.Random;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.BufferedInputStream;

/**
 * Clase para formalizar un Laberinto.
 */
public class Laberinto {

    /* */
    private int filas;
    private int colums;
    private long seed;
    private Random random;
    private Casilla[][] casillas;
    
    /**
     *
     */
    public Laberinto(int filas, int colums, long seed) {
        this.filas = filas;
        this.colums = colums;
        this.seed = seed;
        this.random = new Random(seed);
	this.casillas = new Casilla[filas][colums];
	for (int y = 0; y < filas; y++)
            for (int x = 0; x < colums; x++)
		// Por definición, ponemos todas la paredes.
		casillas[y][x] = new Casilla(this.random.nextInt(16), true, true, true, true, false);
    }

    /**
     *
     */
    public Laberinto(InputStream in) throws IOException {
        byte[] inicio = new byte[6];
	if (in.read(inicio, 0, 6) != 6)
	    throw new IOException("Error - #07: El archivo no es válido.");
	if (inicio[0] != 0x4d || inicio[1] != 0x41 || inicio[2] != 0x5a || inicio[3] != 0x45)
            throw new IOException("Erro - #09: Archivo inválido, los bytes iniciales no son los correctos.");
        this.filas = inicio[4] & 0xFF;
        this.colums = inicio[5] & 0xFF;
        this.casillas = new Casilla[filas][colums];
	int c = 0;
	int z = 0;
	int x = 0;
	int y = 0;
	while ((z = in.read()) != -1){
	    c++;
	    if (y == this.colums) { //Reiniciamos las columnas. 
		y = 0;
		x++; //Siguiente fila.
	    }
	    int data = z;
	    int xp = data >> 4;
	    int pared = data & 0x0F;
	    casillas[x][y++] = new Casilla(xp,
					   (pared & 0x01) != 0, // Este
					   (pared & 0x02) != 0, // Norte
					   (pared & 0x04) != 0, // Oeste
					   (pared & 0x08) != 0, // Sur
					   false);
        }
	if (c != this.filas*this.colums)
            throw new IOException("Error - #07: El archivo no es válido.");
    }

    /* */
    public int getFilas() {
        return filas;
    }

    /* */
    public int getColums() {
        return colums;
    }

    /* */
    public Casilla[][] getCasillas() {
        return casillas;
    }
    
    /* */
    public void generaLaberinto() {
        boolean[][] visitados = new boolean[filas][colums];
        sigueDFS(0, 0, visitados);
	casillas[filas-1][colums-1].setParedEste(false);
    }

    /**
     *
     */
    private void sigueDFS(int y, int x, boolean[][] visitados) {
        visitados[y][x] = true;
        // Recorrer las direcciones aleatoreamente.
        int[] direcciones = {0, 1, 2, 3};
        for (int i = 0; i < 4; i++) {
            int j = random.nextInt(4);
            int t = direcciones[i];
            direcciones[i] = direcciones[j];
            direcciones[j] = t;
        }
        for (int direccion : direcciones) {
            int y1 = y, x1 = x;
            switch (direccion) {
	    case 0: // Norte
		y1--;
		break; 
	    case 1: // Este
		x1++;
		break; 
	    case 2: // Sur
		y1++;
		break; 
	    case 3: // Oeste
		x1--;
		break;
            }
            if (y1 >= 0 && y1 < filas && x1 >= 0 && x1 < colums && !visitados[y1][x1]) {
                // Quitamos las paredes entre casillas.
                if (direccion == 0) { // Norte
                    casillas[y][x].setParedNorte(false);
                    casillas[y1][x1].setParedSur(false);
                } else if (direccion == 1) { // Este
                    casillas[y][x].setParedEste(false);
                    casillas[y1][x1].setParedOeste(false);
                } else if (direccion == 2) { // Sur
                    casillas[y][x].setParedSur(false);
                    casillas[y1][x1].setParedNorte(false);
                } else if (direccion == 3) { // Oeste
                    casillas[y][x].setParedOeste(false);
                    casillas[y1][x1].setParedEste(false);
                }
                sigueDFS(y1, x1, visitados);
            }
        }
    }

    /**
     *
     */
    public void escribeLaberinto(OutputStream out) throws IOException {
	byte m = (byte)0x4d;
	byte a = (byte)0x41;
	byte z = (byte)0x5a;
	byte e = (byte)0x45;
	byte alto = (byte)(filas & 0xFF);
	byte ancho = (byte)(colums & 0xFF);
	
	try {
	    out.write(m);
	    out.write(a);
	    out.write(z);
	    out.write(e);
	    out.write(alto);
	    out.write(ancho);
	    for (int y = 0; y < filas; y++) {
		for (int x = 0; x < colums; x++) {
		    Casilla casilla = casillas[y][x];
		    int puntaje = casilla.getXP();
		    int data = (casilla.hayParedEste() ? 0x01 : 0) |
			(casilla.hayParedNorte() ? 0x02 : 0) |
			(casilla.hayParedOeste() ? 0x04 : 0) |
			(casilla.hayParedSur() ? 0x08 : 0);
		    int byteFinal = (puntaje << 4) | data;
		    out.write(byteFinal);
		}
	    }
        } catch (IOException ioe) {
	    throw new IOException("Error - #08: Fallo al escribir el archivo.", ioe);
	} finally {
	    out.close();
	}
    }
   
    /**
     *
     */
    public String toSvg() {
	int ejeX1 = 20;
	int ejeX2 = 20;
	int ejeY1 = 20;
	int ejeY2 = 20;
        int hCasilla = 40;
	int wCasilla = 40;
	String svgLab = "";
        for (int y = 0; y < filas; y++) {
            for (int x = 0; x < colums; x++) {
		Casilla casilla = casillas[y][x];
		svgLab += casilla.esSolucion() ?
		    SVGCode.dibujaRectangulo(ejeX1 + 10, ejeY1 + 10, 20, 20, "none", "green"): "";
		svgLab += casilla.hayParedNorte() ?
		    SVGCode.dibujaLinea(ejeX1, ejeY1, ejeX2 + wCasilla, ejeY2, "black") : "";
		svgLab += casilla.hayParedEste() ?
		    SVGCode.dibujaLinea(ejeX1 + wCasilla, ejeY1, ejeX2 + wCasilla,
					ejeY2 + hCasilla, "black"): "";
                svgLab += casilla.hayParedSur() ?
		    SVGCode.dibujaLinea(ejeX1, ejeY1 + hCasilla, ejeX2 + wCasilla,
					ejeY2  + hCasilla, "black") : "";
                svgLab += casilla.hayParedOeste() ?
		    SVGCode.dibujaLinea(ejeX1, ejeY1, ejeX2, ejeY2 + hCasilla, "black"): "";
		ejeX1 += wCasilla;
		ejeX2 += wCasilla;
	    }
	    ejeY1 += hCasilla;
	    ejeY2 += hCasilla;
	    ejeX1 = 20;
	    ejeX2 = 20;
        }
	int anchoSVG = (filas * 41);
	int alturaSVG = (colums * 41);
	String codigoSVG = SVGCode.xml() +
          	           SVGCode.inicioSVG(anchoSVG, alturaSVG) +
	                   svgLab +
	                   SVGCode.finSVG();
	return codigoSVG;
    }
}
