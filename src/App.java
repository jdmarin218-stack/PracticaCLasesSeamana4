
import servicios.Carro;
import servicios.EnsamblarChasis;
import servicios.EnsambleCarroceria;
import servicios.EnsamblePotencia;
import servicios.Moto;
import servicios.Patineta;
import servicios.Pintar;
import servicios.Vehiculo;



public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Ensambladora YAMAHA");

        Vehiculo ferrari = new  Carro(new EnsamblarChasis(), new EnsambleCarroceria(), new Pintar());
        Vehiculo honda = new  Moto(new EnsamblarChasis(), new EnsambleCarroceria(), new Pintar());
        Vehiculo patineta = new  Patineta(new EnsamblarChasis(), new EnsambleCarroceria(), new Pintar(), new EnsamblePotencia());


        ferrari.fabricar();
        honda.fabricar();
        patineta.fabricar();
        
    }
}
