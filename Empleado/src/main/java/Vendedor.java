
import com.mycompany.empleado.Empleado;
public class Vendedor extends Empleado {

    public Vendedor(String nombre, double salarioBase) {
        super(nombre, salarioBase);
    }
    @Override
    public double calcularSalario() {
        return getSalariobase();
    }
    public double mostarDetalles(){
        System.out.println("El vendedor es: "+getNombre()+" y el salario es: "+calcularSalario());
        return 0; 
    }
}
