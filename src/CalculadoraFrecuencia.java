import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CalculadoraFrecuencia {

    public static List<FilaFrecuencia> calcularTabla(int[] datos) {
        int n = datos.length;

        Map<Integer, Long> conteo = IntStream.of(datos)
                .boxed()
                .collect(Collectors.groupingBy(i -> i, TreeMap::new, Collectors.counting()));

        List<FilaFrecuencia> tabla = new ArrayList<>();
        for (Map.Entry<Integer, Long> e : conteo.entrySet()) {
            int codigo = e.getKey();
            int frecuencia = e.getValue().intValue();
            String nombre = CategoriaMT.fromCodigo(codigo);
            double fr = (double) frecuencia / n;
            double porcentaje = fr * 100.0;
            tabla.add(new FilaFrecuencia(nombre, frecuencia, fr, porcentaje));
        }
        return tabla;
    }
}
