package modelo;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import excepciones.DatosInvalidosException;
import excepciones.DevolucionInvalidaException;
import excepciones.PlazoExcedidoException;
import patron.Politica;

public abstract class Prestamo {
    private final int id; 
    private final String codigo;
    private final String nombre;
    private final String documento; 
    private final LocalDate inicio;
    private final LocalDate limite;
    private final LocalDate devolucion; 
    private Politica politica;

    protected Prestamo(int id,String codigo,String nombre,String documento,LocalDate inicio,LocalDate limite,LocalDate devolucion,Politica politica,int max){
        if(codigo==null||codigo.isBlank()||nombre==null||nombre.isBlank()||documento==null||documento.isBlank()||inicio==null||limite==null||politica==null) 
            throw new DatosInvalidosException("Complete los datos obligatorios");
        if(limite.isBefore(inicio)||ChronoUnit.DAYS.between(inicio,limite)>max) 
            throw new PlazoExcedidoException("Plazo inválido: máximo "+max+" días");
        if(devolucion!=null&&devolucion.isBefore(inicio)) 
            throw new DevolucionInvalidaException("Devolución anterior al préstamo");
        this.id=id;
        this.codigo=codigo.trim().toUpperCase(java.util.Locale.ROOT);
        this.nombre=nombre.trim();
        this.documento=documento.trim();
        this.inicio=inicio;this.limite=limite;
        this.devolucion=devolucion;this.politica=politica; 
    }

    //metodos getters
    public int getId(){
        return id;
    } 
    public String getCodigo(){
        return codigo;
    } 
    public String getNombre(){
        return nombre;
    } 
    public String getDocumento(){
        return documento;
    } 
    public LocalDate getInicio(){
        return inicio;
    } 
    public LocalDate getLimite(){
        return limite;
    } 
    public LocalDate getDevolucion(){
        return devolucion;
    } 
    public Politica getPolitica(){
        return politica;
    }
    
    //metodo setter
    public void setPolitica(Politica p){
        if(p==null)
            throw new DatosInvalidosException("Política requerida");
        politica=p;
    }

    // Lógica de negocio
    public long calcularRetraso(LocalDate fecha){
        long diasRetraso=ChronoUnit.DAYS.between(limite,fecha);
        return diasRetraso>0?diasRetraso:0;
    }

    protected long calcularDiasRetraso(){
        return devolucion==null?0:calcularRetraso(devolucion);
    }

    //metodos abstractos
    public abstract String getTipo(); 
    public abstract double calcularMultaBase();

    //uso Strategy
    public double calcularMultaFinal(){
        return politica.aplicar(calcularMultaBase());
    }

}
