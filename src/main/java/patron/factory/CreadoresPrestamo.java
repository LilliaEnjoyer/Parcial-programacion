package patron.factory;

import java.util.Map;

// Selecciona un creador existente;
public final class CreadoresPrestamo {
    private static final Map<String, CreadorPrestamo> CREADORES = Map.of(
        "Libro", new CreadorLibro(),
        "Portátil", new CreadorPortatil(),
        "Kit", new CreadorKit()
    );

    private CreadoresPrestamo() {}

    public static CreadorPrestamo seleccionar(String tipo) {
        CreadorPrestamo creador = CREADORES.get(tipo);
        if (creador == null) throw new IllegalArgumentException("Tipo desconocido");
        return creador;
    }
}
