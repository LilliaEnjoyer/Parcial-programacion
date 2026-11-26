package patron.factory;

import java.time.LocalDate;
import modelo.Prestamo;
import modelo.Libro;
import patron.Politica;

public class CreadorLibro extends CreadorPrestamo {
    @Override
    protected Prestamo crearPrestamo(int id, String codigo, String nombre, String documento, LocalDate inicio, LocalDate limite, LocalDate devolucion, Politica politica, double valor, int componentes, int faltantes) {
        return new Libro(id, codigo, nombre, documento, inicio, limite, devolucion, politica);
    }
}
