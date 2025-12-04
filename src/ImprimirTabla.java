import java.util.List;

public class ImprimirTabla {

    public static void imprimir(List<FilaFrecuencia> tabla, int totalDatos) {
        System.out.println("TABLA DE FRECUENCIAS DE LA VARIABLE MEDIOS DE TRANSPORTE");
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-10s %8s %12s %10s%n", "MT", "f", "fr", "%");

        double sumaFR = 0.0;
        double sumaPorcentaje = 0.0;

        for (FilaFrecuencia fila : tabla) {
            sumaFR += fila.fr;
            sumaPorcentaje += fila.porcentaje;

            System.out.printf(
                    "%-10s %8d %12.2f %9.0f%%%n",
                    fila.mt,
                    fila.f,
                    fila.fr,
                    fila.porcentaje
            );
        }

        System.out.println("----------------------------------------------------------");
        System.out.printf(
                "%-10s %8d %12.2f %9.0f%%%n",
                "TOTAL",
                totalDatos,
                sumaFR,
                sumaPorcentaje
        );
    }
}
