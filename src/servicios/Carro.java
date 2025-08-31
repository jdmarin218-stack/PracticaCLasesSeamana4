package servicios;

public class Carro extends Vehiculo {

    public Carro(IEtapa etapa1, IEtapa etapa2, IEtapa etapa3) {
        super(etapa1, etapa2, etapa3);
    }

    @Override
    public void fabricar() {
        System.out.println("Fabricando CARRO");
        etapa1.ejecutar();
        etapa2.ejecutar();
        etapa3.ejecutar();
        
    }

}
