public class CategoriaMT {

    public static String getNombre(int valor) {
        switch (valor) {
            case 1:  return "CARRO";
            case 2:  return "AVION";
            case 3:  return "TREN";
            case 4:  return "BARCO";
            default: return "OTRO";  // por si aparece algún número no esperado
        }
    }
}
