package mx.unam.ciencias.edd.proyecto2;

/**
 * Enumeración para los campos de las estructuras de datos.
 */
public enum CampoEstructuras {

    /* */
    PILA,
    COLA,
    LISTA,
    ARBOL_BINARIO_C,
    ARBOL_BINARIO_O,
    ARBOL_ROJINEGRO,
    ARBOL_AVL,
    GRAFICA,
    MONTICULO_MINIMO,
    /* */
    ERROR;

    /**
     *
     */
    public static CampoEstructuras estructura(String e) {
	switch (e) {
	case "Pila":                   return PILA;
	case "Cola":                   return COLA;
	case "Lista":                  return LISTA;
	case "ArbolBinarioCompleto":   return ARBOL_BINARIO_C;
	case "ArbolBinarioOrdenado":   return ARBOL_BINARIO_O;
	case "ArbolRojinegro":         return ARBOL_ROJINEGRO;
	case "ArbolAVL":               return ARBOL_AVL;
	case "Grafica":                return GRAFICA;
	case "MonticuloMinimo":        return MONTICULO_MINIMO;
	default:                       return ERROR;
	}
    }
}
