public enum CategoriaMT {
    CARRO(1, "CARRO"),
    AVION(2, "AVION"),
    TREN(3, "TREN"),
    BARCO(4, "BARCO"),
    OTRO(-1, "OTRO");

    private final int codigo;
    private final String nombre;

    CategoriaMT(int codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public static String fromCodigo(int codigo) {
        for (CategoriaMT c : values()) {
            if (c.codigo == codigo) return c.nombre;
        }
        return OTRO.nombre;
    }
}
