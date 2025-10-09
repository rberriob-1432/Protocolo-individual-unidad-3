
import com.mycompany.empleado.Empleado;
public class Gerente extends Empleado {
private double bono;
    public Gerente(String nombre, double salarioBase, double bono) {
        super(nombre, salarioBase);
        this.bono=bono;
    }
    public double getBono(){
        return bono;
    }
    @Override
    public double calcularSalario() { 
        return getBono()+getSalariobase();
    }
    public double mostarDetalles(){
        System.out.println("El gerente es: "+getNombre()+" y el salario es: "+calcularSalario());
        return 0; 
    }
}
