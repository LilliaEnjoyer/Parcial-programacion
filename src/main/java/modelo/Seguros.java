package modelo;

public final class Seguros {
    private Seguros() { }

    public static double calcular(Prestamo prestamo) {
        if (prestamo instanceof Asegurable asegurable) {
            return asegurable.calcularSeguro();
        }
        return 0;
    }
}
