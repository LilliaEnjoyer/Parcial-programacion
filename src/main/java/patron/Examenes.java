package patron;

public class Examenes implements Politica { 
    public double aplicar(double base){
        return Math.min(base*2,100000);
    } 
    public String getNombre(){
        return "Semana de exámenes";
    } 
}
