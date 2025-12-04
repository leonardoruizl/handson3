import java.util.List;
import java.util.Locale;

public class ImprimirTablaClases {

    public static void imprimir(List<ClaseFrecuencia> tabla, int totalDatos) {
        Locale.setDefault(Locale.US);
        System.out.println("TABLA POR CLASES");
        System.out.println("-------------------------------------------------------------------------------");
        System.out.printf("%-6s %-22s %-6s %-15s %-6s %-8s %-8s %-12s%n",
                "Clase", "Límite de clase", "f", "Punto Medio Xc", "Fa", "fr", "fra", "Porcentaje %");
        System.out.println("-------------------------------------------------------------------------------");

        for (int i = 0; i < tabla.size(); i++) {
            ClaseFrecuencia c = tabla.get(i);
            int clase = i + 1;
            String limite = String.format("%.2f - %.2f", c.limiteInferior(), c.limiteSuperior());
            int f = c.frecuencia();
            double xc = c.marcaClase();
            int fa = c.frecuenciaAcumulada();
            double fr = c.fr();
            double fra = c.frAcumulada();
            double por = c.porcentaje();

            System.out.printf("%-6d %-22s %-6d %-15.2f %-6d %-8.4f %-8.4f %10.2f%%%n",
                    clase, limite, f, xc, fa, fr, fra, por);
        }

        System.out.println("-------------------------------------------------------------------------------");
        System.out.printf("%-6s %-22s %-6d %-15s %-6s %-8.4f %-8.4f %10.2f%%%n",
                "TOTAL", "n = " + totalDatos, totalDatos, "", "", 1.0, 1.0, 100.0);
    }

    public static void imprimirMedidas(ResultadoMedidas r) {
        System.out.println();
        System.out.println("MEDIDAS DE TENDENCIA CENTRAL (para datos agrupados)");
        System.out.println("----------------------------------------------");
        System.out.printf("Media (promedio): %.4f%n", r.media());
        System.out.printf("Moda:             %.4f%n", r.moda());
        System.out.printf("Mediana:          %.4f%n", r.mediana());
    }
}
