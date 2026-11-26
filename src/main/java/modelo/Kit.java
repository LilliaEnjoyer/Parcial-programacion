package modelo; 

import java.time.LocalDate;

import excepciones.ComponentesInvalidosException;
import excepciones.DevolucionInvalidaException;
import patron.Politica;


public class Kit extends Prestamo implements Asegurable {
    private final int componentes;
    private final int faltantes;
    
    public Kit(int id,String c,String n,String d,LocalDate i,LocalDate l,LocalDate r,Politica p,int total,int falta){
        super(id,c,n,d,i,l,r,p,7);
        if(total<1||total>50)
            throw new ComponentesInvalidosException("Componentes entre 1 y 50");
        if(falta<0||falta>total||(r==null&&falta!=0))
            throw new DevolucionInvalidaException("Componentes faltantes inválidos");
        componentes=total;faltantes=falta;
    }

    @Override
    public String getTipo(){
        return "Kit";
    } 
    @Override
    public double calcularMultaBase(){
        return calcularDiasRetraso()*3000.0+faltantes*5000.0;
    } 
    @Override
    public double calcularSeguro(){
        return 2000;
    } 
    public int getComponentes(){
        return componentes;
    } 
    public int getFaltantes(){
        return faltantes;
    } 
}
