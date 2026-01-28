package mx.unam.ciencias.edd;

/**
 * Clase para métodos estáticos con dispersores de bytes.
 */
public class Dispersores {

    /* Constructor privado para evitar instanciación. */
    private Dispersores() {}

    /**
     * Función de dispersión XOR.
     * @param llave la llave a dispersar.
     * @return la dispersión de XOR de la llave.
     */
    public static int dispersaXOR(byte[] llave) {
        // Aquí va su código.
	int r = 0;
	for (int n = 0; n < llave.length; n += 4) {
	    byte w = llave[n];
	    byte x = n + 1 < llave.length ? llave[n + 1] : 0;
	    byte y = n + 2 < llave.length ? llave[n + 2] : 0;
	    byte z = n + 3 < llave.length ? llave[n + 3] : 0;
	    r ^= combina(w, x, y, z);
	}
	return r;
    }

    /**
     * Función de dispersión de Bob Jenkins.
     * @param llave la llave a dispersar.
     * @return la dispersión de Bob Jenkins de la llave.
     */
    public static int dispersaBJ(byte[] llave) {
        // Aquí va su código.	
       	int a = 0x9E3779B9;
        int b = 0x9E3779B9;
        int c = 0xFFFFFFFF;
        int offset = 0;
	while (offset <= llave.length) {
	    byte w, x, y, z;
	    w = offset < llave.length ? llave[offset] : 0;
	    x = offset + 1 < llave.length ? llave[offset + 1] : 0;
	    y = offset + 2 < llave.length ? llave[offset + 2] : 0;
	    z = offset + 3 < llave.length ? llave[offset + 3] : 0;
	    a += combina(z, y, x, w);
	    offset += + 4;
	    byte f, g, h, i;
	    f = offset < llave.length ? llave[offset] : 0;
	    g = offset + 1 < llave.length ? llave[offset + 1] : 0;
	    h = offset + 2 < llave.length ? llave[offset + 2] : 0;
	    i = offset + 3 < llave.length ? llave[offset + 3] : 0;
            b += combina(i, h, g, f);
	    offset += 4;
	    byte l, m, n, o;
	    if (offset + 4 <= llave.length) {
		l = offset < llave.length ? llave[offset] : 0;
		m = offset + 1 < llave.length ? llave[offset + 1] : 0;
		n = offset + 2 < llave.length ? llave[offset + 2] : 0;
		o = offset + 3 < llave.length ? llave[offset + 3] : 0;
	    }
	    else {
		c += llave.length;
		l = 0;
		m = offset < llave.length ? llave[offset] : 0;
		n = offset + 1 < llave.length ? llave[offset + 1] : 0;
		o = offset + 2 < llave.length ? llave[offset + 2] : 0;
	    }
	    c += combina(o, n, m, l);
	    offset += 4;
	    a -= b + c;
	    a ^= (c >>> 13);
	    b -= c + a;
	    b ^= (a << 8);
	    c -= a + b;
	    c ^= (b >>> 13);
	    a -= b + c;
	    a ^= (c >>> 12);
	    b -= c + a;
	    b ^= (a << 16);
	    c -= a + b;
	    c ^= (b >>> 5);
	    a -= b + c;
	    a ^= (c >>> 3);
	    b -= c + a;
	    b ^= (a << 10);
	    c -= a + b;
	    c ^= (b >>> 15);
        }
	return c;
    }
    
    /**
     * Función de dispersión Daniel J. Bernstein.
     * @param llave la llave a dispersar.
     * @return la dispersión de Daniel Bernstein de la llave.
     */
    public static int dispersaDJB(byte[] llave) {
        // Aquí va su código.
	int d = 5381;
	for (int j = 0; j < llave.length; j++)
	    d += (d << 5) + (llave[j] & 0xFF);
	return d;
    }

    /**
     *
     */
    private static int combina(byte a, byte b, byte c, byte d) {
	return ((a & 0xFF) << 24) | ((b & 0xFF) << 16) | ((c & 0xFF) << 8) | (d & 0xFF);
    }
}
