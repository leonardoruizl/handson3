import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class CalculadoraFrecuencia {

    public static List<FilaFrecuencia> calcularTabla(int[] datos) {

        Map<Integer, Integer> conteo = new TreeMap<>();

        for (int valor : datos) {
            conteo.merge(valor, 1, Integer::sum);
        }

        int n = datos.length;
        List<FilaFrecuencia> tabla = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entrada : conteo.entrySet()) {
            int codigo = entrada.getKey();   // número del dataset
            int f = entrada.getValue();      // frecuencia absoluta


            String mt = CategoriaMT.getNombre(codigo);

            double fr = (double) f / n;      // frecuencia relativa
            double porcentaje = fr * 100.0;  // en %

            tabla.add(new FilaFrecuencia(mt, f, fr, porcentaje));
        }

        return tabla;
    }
}
