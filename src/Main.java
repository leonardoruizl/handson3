import java.util.List;

public class Main {
    public static void main(String[] args) {
        double[] datos = DataSet.getDatos();

        List<ClaseFrecuencia> tablaClases = CalculadoraClases.calcular(datos);
        ImprimirTablaClases.imprimir(tablaClases, datos.length);

        ResultadoMedidas medidas = CalculadoraMedidas.calcular(tablaClases, datos.length);
        ImprimirTablaClases.imprimirMedidas(medidas);
    }
}
