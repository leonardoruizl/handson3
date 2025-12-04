import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[] datos = DataSet.getDatos();
        if (datos.length >= 30) {
            List<ClaseFrecuencia> tablaClases = CalculadoraClases.calcular(datos);
            ImprimirTablaClases.imprimir(tablaClases, datos.length);
        } else {
            List<FilaFrecuencia> tabla = CalculadoraFrecuencia.calcularTabla(datos);
            ImprimirTabla.imprimir(tabla, datos.length);
        }
    }
}
