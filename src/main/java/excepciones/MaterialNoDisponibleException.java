package excepciones;
public class MaterialNoDisponibleException extends RuntimeException { 
    public MaterialNoDisponibleException(String mensaje){
        super(mensaje);
    } 
}
