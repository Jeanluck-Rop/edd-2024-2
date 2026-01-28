package mx.unam.ciencias.edd.proyecto3;

import mx.unam.ciencias.edd.Lista;
import mx.unam.ciencias.edd.Cola;

/**
 * Clase para "intentar" resolver un laberinto.
 */
public class Resuelve {

    /**
     *
     */
    public static void resolverLaberinto(Laberinto laberinto) throws Exception{
        int filas = laberinto.getFilas();
        int colums = laberinto.getColums();
        Casilla[][] casillas = laberinto.getCasillas();
	
        // Matriz para mantener las distancias desde el inicio.
        int[][] distancias = new int[filas][colums];
        for (int i = 0; i < filas; i++)
            for (int j = 0; j < colums; j++)
                distancias[i][j] = Integer.MAX_VALUE;
	
	// Cola para realizar la búsqueda por amplitud.AA
	Cola<int[]> c = new Cola<>();
        c.mete(new int[]{0, 0});
        distancias[0][0] = 0;
	
        // Movimientos: Norte, Este, Sur, Oeste, en los que recorremos.
        int[] mueveX = {0, 1, 0, -1};
        int[] mueveY = {-1, 0, 1, 0};
        while (!c.esVacia()) {
            int[] ubicacion = c.saca();
            int y1 = ubicacion[0];
            int x1 = ubicacion[1];
            for (int i = 0; i < 4; i++) {
                int y2 = y1 + mueveY[i];
                int x2 = x1 + mueveX[i];
                if (y2 >= 0 && y2 < filas && x2 >= 0 && x2 < colums) {
		    boolean noPared = false;
		    if (i == 0 && !casillas[y1][x1].hayParedNorte())
			noPared = true;
                    if (i == 1 && !casillas[y1][x1].hayParedEste())
			noPared = true;
                    if (i == 2 && !casillas[y1][x1].hayParedSur())
			noPared = true;
                    if (i == 3 && !casillas[y1][x1].hayParedOeste())
			noPared = true;
                    if (noPared && distancias[y2][x2] > distancias[y1][x1] + 1) {
                        distancias[y2][x2] = distancias[y1][x1] + 1;
                        c.mete(new int[]{y2, x2});
                    }
		}
	    }
        }
	// Backtrack de la ruta de la solución.
	if (distancias[filas - 1][colums - 1] == Integer.MAX_VALUE)
	    throw new Exception("Error - #10: No se encontró la solución.");
        else {
	    casillas[0][0].setParedOeste(false);
	    casillas[filas - 1][colums - 1].setParedEste(false);
	    int y = filas - 1;
            int x = colums - 1;
            while (y != 0 || x != 0) {
                casillas[y][x].setSolucion(true);
                for (int i = 0; i < 4; i++) {
                    int y2 = y - mueveY[i];
                    int x2 = x - mueveX[i];
                    if (y2 >= 0 && y2 < filas && x2 >= 0 && x2 < colums) {
                        if (distancias[y2][x2] == distancias[y][x] - 1) {
                            y = y2;
                            x = x2;
                            break;
                        }
                    }
                }
            }
            casillas[0][0].setSolucion(true); // Marcamos el inicio.
	    casillas[filas - 1][colums - 1].setSolucion(true); // Marcamos el final.
        }
    }
}
