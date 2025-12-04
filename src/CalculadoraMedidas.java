import java.util.List;

public class CalculadoraMedidas {
    public static ResultadoMedidas calcular(List<ClaseFrecuencia> tabla, int totalDatos) {
        if (tabla.isEmpty()) return new ResultadoMedidas(Double.NaN, Double.NaN, Double.NaN);

        int n = totalDatos;

        // Media: sum(fi * xi) / n
        double sumaFiXi = 0.0;
        for (ClaseFrecuencia c : tabla) {
            sumaFiXi += c.frecuencia() * c.marcaClase();
        }
        double media = sumaFiXi / n;

        // Mediana: L + ((n/2 - F_prev) / f_med) * h
        double mediana = Double.NaN;
        for (int i = 0; i < tabla.size(); i++) {
            ClaseFrecuencia c = tabla.get(i);
            if (c.frecuenciaAcumulada() >= (n + 1) / 2.0) {
                double L = c.limiteInferior();
                int f = c.frecuencia();
                int Fprev = c.frecuenciaAcumulada() - f;
                double h = c.limiteSuperior() - c.limiteInferior();
                if (f == 0) {
                    mediana = c.marcaClase();
                } else {
                    mediana = L + ((n / 2.0 - Fprev) / (double) f) * h;
                }
                break;
            }
        }

        // Moda: L + ((f1 - f0) / (2*f1 - f0 - f2)) * h
        int idxModal = 0;
        int maxF = -1;
        for (int i = 0; i < tabla.size(); i++) {
            if (tabla.get(i).frecuencia() > maxF) {
                maxF = tabla.get(i).frecuencia();
                idxModal = i;
            }
        }
        double moda;
        ClaseFrecuencia modal = tabla.get(idxModal);
        int f1 = modal.frecuencia();
        int f0 = (idxModal - 1 >= 0) ? tabla.get(idxModal - 1).frecuencia() : 0;
        int f2 = (idxModal + 1 < tabla.size()) ? tabla.get(idxModal + 1).frecuencia() : 0;
        double hModal = modal.limiteSuperior() - modal.limiteInferior();
        double denominador = (2.0 * f1 - f0 - f2);
        if (denominador == 0.0) {
            moda = modal.marcaClase();
        } else {
            moda = modal.limiteInferior() + ((f1 - f0) / denominador) * hModal;
        }

        return new ResultadoMedidas(media, moda, mediana);
    }
}
