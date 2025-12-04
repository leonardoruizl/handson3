import java.util.List;
import java.util.Locale;

public class ImprimirTablaClases {

    public static void imprimir(List<ClaseFrecuencia> tabla, int totalDatos) {
        Locale.setDefault(Locale.US); // para punto decimal consistente
        System.out.println("TABLA POR CLASES");
        System.out.println("--------------------------------------------------------------------");
        System.out.printf("%-6s %-18s %-8s %-15s %-6s %-8s %-8s %-12s%n",
                "Clase", "Límite de clase", "f", "Punto Medio Xc", "Fa", "fr", "fra", "Porcentaje %");
        System.out.println("--------------------------------------------------------------------");

        for (int i = 0; i < tabla.size(); i++) {
            ClaseFrecuencia c = tabla.get(i);
            int clase = i + 1;
            String limite = String.format("%d - %d", (int) c.limiteInferior(), (int) c.limiteSuperior());
            int f = c.frecuencia();
            double xc = c.marcaClase();
            int fa = c.frecuenciaAcumulada();
            double fr = c.fr();
            double fra = c.frAcumulada();
            double por = c.porcentaje();

            System.out.printf("%-6d %-18s %-8d %-15.2f %-6d %-8.2f %-8.2f %8.0f%%%n",
                    clase, limite, f, xc, fa, fr, fra, por);

        }

        System.out.println("--------------------------------------------------------------------");
        // Fila TOTAL: colocar n en "Límite de clase", frecuencia total y fr total = 1.00, porcentaje = 100%
        System.out.printf("%-6s %-18s %-8d %-15s %-6s %-8.2f %-8.2f %8.0f%%%n",
                "TOTAL", "n = " + totalDatos, totalDatos, "", "", 1.00, 1.00, 100.0);
    }
}
