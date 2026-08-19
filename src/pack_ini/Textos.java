package pack_ini;

/* Utilidades compartidas para comparar y formatear textos */
public final class Textos {

    private Textos() {
    }

    public static boolean estaVacio(String texto) {
        return texto == null || texto.isEmpty();
    }

    public static boolean esAfirmativo(String texto) {
        return "Y".equalsIgnoreCase(texto) || "Yes".equalsIgnoreCase(texto);
    }

    public static String describe(String etiqueta, Object valor) {
        return etiqueta + " " + valor;
    }

    public static String describe(String etiqueta, Object valor, String unidad) {
        return etiqueta + " " + valor + " " + unidad;
    }
}
