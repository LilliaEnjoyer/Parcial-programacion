package patron.factory;

import java.time.LocalDate;
import modelo.Prestamo;
import modelo.Portatil;
import patron.Politica;

public class CreadorPortatil extends CreadorPrestamo {
    @Override
    protected Prestamo crearPrestamo(int id, String codigo, String nombre, String documento, LocalDate inicio, LocalDate limite, LocalDate devolucion, Politica politica, double valor, int componentes, int faltantes) {
        return new Portatil(id, codigo, nombre, documento, inicio, limite, devolucion, politica, valor);
    }
}
