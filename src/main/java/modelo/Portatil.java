package modelo;

import java.time.LocalDate;

import excepciones.ValorComercialInvalidoException;
import patron.Politica;

public class Portatil extends Prestamo implements Asegurable {
    private final double valor;
    public Portatil(int id, String codigo, String nombre, String documento,LocalDate inicio, LocalDate limite, LocalDate devolucion,Politica politica, double valor) {
        super(id, codigo, nombre, documento, inicio, limite, devolucion, politica, 3);
        if (!Double.isFinite(valor) || valor <= 0)
            throw new ValorComercialInvalidoException("Valor comercial mayor que cero");
        this.valor = valor;
    }

    @Override
    public String getTipo() {
        return "Portátil"; 
    }
    @Override
    public double calcularMultaBase() {
        return calcularDiasRetraso() * 10000.0;
    }

    @Override
    public double calcularSeguro() {
        return valor * 0.02;
    }
    
    public double getValor() {
        return valor;
    }
}
