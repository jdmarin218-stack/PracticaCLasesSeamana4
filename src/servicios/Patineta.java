package servicios;

public class Patineta extends Vehiculo {

    public Patineta(IEtapa etapa1, IEtapa etapa2, IEtapa etapa3, IEtapa etapa4) {
        super(etapa1, etapa2, etapa3, etapa4);
    }

    @Override
    public void fabricar() {
        System.out.println("Fabricando PATINETA");
        etapa1.ejecutar();
        etapa2.ejecutar();
        etapa3.ejecutar();
        etapa4.ejecutar();
    }

}
