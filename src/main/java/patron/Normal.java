package patron; 

public class Normal implements Politica { 
    public double aplicar(double base){
        return base;
    } 
    public String getNombre(){
        return "Normal";
    } 
}
