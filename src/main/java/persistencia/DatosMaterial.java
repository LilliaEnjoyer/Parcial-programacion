package persistencia;

import modelo.Kit;
import modelo.Portatil;
import modelo.Prestamo;

/** Adapta los datos particulares al formulario y a la tabla SQL única. */
public class DatosMaterial {
    private final double valor;
    private final int componentes;
    private final int faltantes;

    public DatosMaterial(Prestamo prestamo) {
        valor = prestamo instanceof Portatil portatil ? portatil.getValor() : 0;
        componentes = prestamo instanceof Kit kit ? kit.getComponentes() : 0;
        faltantes = prestamo instanceof Kit kit ? kit.getFaltantes() : 0;
    }

    public double getValor() { 
        return valor; 
    }
    public int getComponentes() { 
        return componentes; 
    }
    public int getFaltantes() {
        return faltantes; 
    }
}
