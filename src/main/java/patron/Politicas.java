package patron;

import java.util.Map;

public final class Politicas {
    private static final Map<String, Politica> POLITICAS = Map.of(
        "Normal", new Normal(),
        "Docente", new Docente(),
        "Semana de exámenes", new Examenes()
    );
    private Politicas() {}
    public static Politica seleccionar(String nombre) {
        Politica politica = POLITICAS.get(nombre);
        if (politica == null) throw new IllegalArgumentException("Política desconocida");
        return politica;
    }
}
