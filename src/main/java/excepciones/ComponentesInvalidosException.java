package excepciones;
public class ComponentesInvalidosException extends RuntimeException { 
    public ComponentesInvalidosException(String mensaje){
        super(mensaje);
    } 
}
