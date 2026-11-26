package patron.factory;

import java.time.LocalDate;
import modelo.Prestamo;
import patron.Politica;

public abstract class CreadorPrestamo {
    public final Prestamo crear(int id, String codigo, String nombre, String documento, LocalDate inicio, LocalDate limite, LocalDate devolucion, Politica politica, double valor, int componentes, int faltantes) {
        return crearPrestamo(id, codigo, nombre, documento, inicio, limite, devolucion, politica, valor, componentes, faltantes);
    }

    // Factory Method: las subclases deciden qué objeto construir.
    protected abstract Prestamo crearPrestamo(int id, String codigo, String nombre, String documento, LocalDate inicio, LocalDate limite, LocalDate devolucion, Politica politica, double valor, int componentes, int faltantes);
}
