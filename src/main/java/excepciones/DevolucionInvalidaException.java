package excepciones;
public class DevolucionInvalidaException extends RuntimeException { 
    public DevolucionInvalidaException(String mensaje){
        super(mensaje);
    } 
}
