package excepciones;
public class PlazoExcedidoException extends RuntimeException { 
    public PlazoExcedidoException(String mensaje){
        super(mensaje);
    } 
}
