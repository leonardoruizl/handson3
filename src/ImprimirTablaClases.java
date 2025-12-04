import java.util.List;

public class ImprimirTablaClases {

    public static void imprimir(List<ClaseFrecuencia> tabla, int totalDatos) {
        System.out.println("TABLA POR CLASES");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-15s %-10s %6s %6s %8s %10s%n", "LI - LS", "Marca", "f", "FA", "fr", "frAc");
        for (ClaseFrecuencia c : tabla) {
            System.out.printf(
                    "%6.0f - %-6.0f %10.2f %6d %6d %8.4f %10.4f%n",
                    c.limiteInferior(),
                    c.limiteSuperior(),
                    c.marcaClase(),
                    c.frecuencia(),
                    c.frecuenciaAcumulada(),
                    c.fr(),
                    c.frAcumulada()
            );
        }
        System.out.println("---------------------------------------------------------------");
        System.out.printf("TOTAL datos: %d%n", totalDatos);
    }
}
