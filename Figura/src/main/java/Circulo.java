
import com.mycompany.figura.Figura;

public class Circulo extends Figura{
private double radio;
public Circulo(double radio){
    this.radio=radio;
}
public double getRadio(){
    return radio;
}
    @Override
    public double calcularArea() {
return Math.PI *(Math.pow(getRadio(), 2));
    }
   public void mostrarResultados(){
    System.out.println("El area es: "+(calcularArea()));
}
}
