package mx.unam.ciencias.edd.proyecto2;

import mx.unam.ciencias.edd.Lista;
import mx.unam.ciencias.edd.Grafica;
import mx.unam.ciencias.edd.ArbolBinarioOrdenado;
import mx.unam.ciencias.edd.ArbolBinarioCompleto;
import mx.unam.ciencias.edd.ArbolRojinegro;
import mx.unam.ciencias.edd.ArbolAVL;

/**
 *
 */
public class Estructura {

    private static String tc = "";
    
    /**
     *
     */
    public static boolean extraeNombre(String tf) {
	tf = tf.trim();
	CampoEstructuras campo = CampoEstructuras.estructura(tf);

	switch (campo) {
	    case PILA:
                tc += tf;
                return  true;
            case COLA:
		tc += tf;
                return  true;
            case LISTA:
		tc += tf;
	        return  true;
	     case ARBOL_BINARIO_C:
		 tc += tf;
                return  true;
            case ARBOL_BINARIO_O:
		tc += tf;
                return  true;
            case ARBOL_ROJINEGRO:
		tc += tf;
                return  true;
	    case ARBOL_AVL:
		tc += tf;
	        return  true;
	    case GRAFICA:
	        tc += tf;
                return true;
            case MONTICULO_MINIMO:
                tc += tf;
		return true;
            default:
                return false;
        }
    }

    /**
     *
     */
    public static String drawGraphic(Lista<Integer> li) {
	CampoEstructuras campo = CampoEstructuras.estructura(tc);

        switch (campo) {
	    case PILA:
		GraphicPila<Integer> gpila = new GraphicPila<>(li);
		 return gpila.dibujaPila();
            case COLA:
		GraphicCola<Integer> gcola = new GraphicCola<>(li);
		return gcola.dibujaCola();
            case LISTA:
		GraphicLista<Integer> glista = new GraphicLista<>(li);
		return glista.dibujaLista();
	    case ARBOL_BINARIO_C:
		 GraphicArbolCompleto<Integer>
		     gabc = new GraphicArbolCompleto<>(new ArbolBinarioCompleto<>(li));
		 String s = gabc.dibujaCom();
		 s += SVGCode.finSVG();
		 return s;
	    case ARBOL_BINARIO_O:
                GraphicArbolOrdenado<Integer>
		    gabo = new GraphicArbolOrdenado<>(new ArbolBinarioOrdenado<>(li));
		return gabo.dibujaArbol();
            case ARBOL_ROJINEGRO:
	        GraphicArbolRojinegro<Integer>
		    garjn = new GraphicArbolRojinegro<>(new ArbolRojinegro<>(li));
		return garjn.dibujaArbol();		
	    case ARBOL_AVL:
		GraphicArbolAVL<Integer>
		    gavl = new GraphicArbolAVL<>(new ArbolAVL<>(li));
		return gavl.dibujaArbol();		
	    case GRAFICA:
		GraphicGrafica<Integer>
		    grafo = new GraphicGrafica<>(validaGrafica(li));
		return grafo.dibujaGrafica();
            case MONTICULO_MINIMO:
		GraphicMonticuloMinimo<Integer>
		    gmm = new GraphicMonticuloMinimo<>(li);
		return gmm.dibujaMonticulo();
            default:
		System.out.println("No se introdujo una estructura de datos valida...");
		System.exit(1);
                return null;		
        }
    }

    /**
     *
     */
    private static <T> Grafica<T> validaGrafica(Lista<T> li) {
        if (li.getElementos() % 2 != 0) {
            System.out.println("Los elementos proporcionados para crear la gráfica deben ser par.");
            System.exit(1);
        }
	Grafica<T> g = new Grafica<>();
	int i = 0;
	for (T v : li)
            if (!g.contiene(v))
                g.agrega(v);
	T u = null;
        for (T v : li) {
	    if (i++ % 2 == 0)
		u = v;
	    else if (u.equals(v))
		continue;
	    else if (!g.sonVecinos(u, v))
                g.conecta(u, v);
	}
        return g;
    }
}
