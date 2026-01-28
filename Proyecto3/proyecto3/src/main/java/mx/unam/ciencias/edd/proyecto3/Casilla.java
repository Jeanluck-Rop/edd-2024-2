package mx.unam.ciencias.edd.proyecto3;

/**
 * Clase para administar los cuartos, o casillas del laberinto.
 */
public class Casilla {

    /* */
    private int xp;
    private boolean pEste;
    private boolean pNorte;
    private boolean pOeste;
    private boolean pSur;
    private boolean solucion;

    /**
     *
     */
    public Casilla(int xp, boolean pEste, boolean pNorte, boolean pOeste, boolean pSur, boolean solucion) {
        this.xp = xp;
        this.pEste = pEste;
        this.pNorte = pNorte;
        this.pOeste = pOeste;
        this.pSur = pSur;
	this.solucion = solucion;
    }

    /* */
    public int getXP() {
        return xp;
    }

    /* */
    public void setXP(int xp) {
        this.xp = xp;
    }

    /* */
    public boolean hayParedEste() {
        return pEste;
    }

    /* */
    public void setParedEste(boolean pEste) {
        this.pEste = pEste;
    }

    /* */
    public boolean hayParedNorte() {
        return pNorte;
    }

    /* */
    public void setParedNorte(boolean pNorte) {
        this.pNorte = pNorte;
    }

    /* */
    public boolean hayParedOeste() {
        return pOeste;
    }

    /* */
    public void setParedOeste(boolean pOeste) {
        this.pOeste = pOeste;
    }

    /* */
    public boolean hayParedSur() {
        return pSur;
    }

    /* */
    public void setParedSur(boolean pSur) {
        this.pSur = pSur;
    }

    /* */
    public boolean esSolucion() {
        return solucion;
    }

    /* */
    public void setSolucion(boolean solucion) {
        this.solucion = solucion;
    }
}
