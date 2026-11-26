package modelo;

import java.time.LocalDate;

import patron.Politica;

public class Libro extends Prestamo {
    public Libro(int id, String codigo, String nombre, String documento,LocalDate inicio, LocalDate limite, LocalDate devolucion, Politica politica) {
        super(id, codigo, nombre, documento, inicio, limite, devolucion, politica, 15);
    }

    @Override
    public String getTipo() {
        return "Libro"; 
    }
    @Override
    public double calcularMultaBase() {
        return calcularDiasRetraso() * 1000.0; 
    }
}
