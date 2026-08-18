package Questao2;

public class Main {
    public static void main(String[] args) {
        IVehicleMaker fabricaToyota = Toyota.getInstance();
        IVehicle meuCarro = fabricaToyota.makeVehicle("Hilux");
        meuCarro.start();
        meuCarro.drive();
        meuCarro.stop();

        IVehicleMaker fabricaHonda = Honda.getInstance();
        IVehicle outroCarro = fabricaHonda.makeVehicle("Civic");
        outroCarro.start();
        outroCarro.drive();
        outroCarro.stop();
    }
}