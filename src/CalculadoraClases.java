import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CalculadoraClases {

    public static List<ClaseFrecuencia> calcular(int[] datos) {
        int n = datos.length;
        if (n < 30) {
            throw new IllegalArgumentException("Se requieren 30 o más datos para agrupar en clases.");
        }

        int min = Arrays.stream(datos).min().getAsInt();
        int max = Arrays.stream(datos).max().getAsInt();

        // Regla de Sturges para número de clases
        double kDouble = 1 + 3.322 * Math.log10(n);
        int k = (int) Math.ceil(kDouble);

        double rango = max - min;
        double ancho = Math.ceil(rango / k);
        if (ancho <= 0) ancho = 1;

        int[] frecuencias = new int[k];
        for (int v : datos) {
            int idx = (int) ((v - min) / ancho);
            if (idx < 0) idx = 0;
            if (idx >= k) idx = k - 1;
            frecuencias[idx]++;
        }

        List<ClaseFrecuencia> tabla = new ArrayList<>();
        int acumulada = 0;
        double acumuladaFr = 0.0;

        for (int i = 0; i < k; i++) {
            double limInf = min + i * ancho;
            double limSup = (i == k - 1) ? max : limInf + ancho;
            // Asegurar que el último límite superior cubra el máximo real
            if (i == k - 1) limSup = Math.max(limSup, max);

            double marca = (limInf + limSup) / 2.0;
            int freq = frecuencias[i];
            acumulada += freq;
            double fr = (double) freq / n;
            acumuladaFr += fr;
            double porcentaje = fr * 100.0;

            tabla.add(new ClaseFrecuencia(limInf, limSup, marca, freq, acumulada, fr, acumuladaFr, porcentaje));
        }

        return tabla;
    }
}
