package patron;

public class Docente implements Politica { 
    public double aplicar(double base){
        return base/2;
    } 
    public String getNombre(){
        return "Docente";
    } 
}
