public class Main {
    public static void main(String[] args){
        Gerente g1=new Gerente("Pepe",3000,100);
        Vendedor v1= new Vendedor ("Adolfo",2000);
        g1.mostarDetalles();
        v1.mostarDetalles();
    }
}
