package patron.factory;

import java.time.LocalDate;

import modelo.Kit;
import modelo.Prestamo;
import patron.Politica;

public class CreadorKit extends CreadorPrestamo {
    @Override
    protected Prestamo crearPrestamo(int id, String codigo, String nombre, String documento, LocalDate inicio, LocalDate limite, LocalDate devolucion, Politica politica, double valor, int componentes, int faltantes) {
        return new Kit(id, codigo, nombre, documento, inicio, limite, devolucion, politica, componentes, faltantes);
    }
}
