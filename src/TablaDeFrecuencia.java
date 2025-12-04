public class TablaDeFrecuencia {

    public static void main(String[] args) {

        int[] datos = DataSet.getDatos();


        java.util.List<FilaFrecuencia> tabla = CalculadoraFrecuencia.calcularTabla(datos);


        ImprimirTabla.imprimir(tabla, datos.length);
    }
}
