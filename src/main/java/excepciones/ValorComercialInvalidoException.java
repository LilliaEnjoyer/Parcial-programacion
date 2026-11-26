package excepciones;
public class ValorComercialInvalidoException extends RuntimeException { 
    public ValorComercialInvalidoException(String mensaje){
        super(mensaje);
    } 
}
