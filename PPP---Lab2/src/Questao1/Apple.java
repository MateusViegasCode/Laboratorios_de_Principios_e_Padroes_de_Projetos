package Questao1;

public class Apple implements FabricanteCelular{
    private static Apple instancia;

    private Apple() {}

    public static Apple getInstance(){
        if (instancia == null){
            instancia = new Apple();
        }
        return instancia;
    }
    public Celular constroiCelular(String modelo) {
        if (modelo.equals("Questao1.IPhoneX"))
            return new IPhoneX();
        if (modelo.equals("Questao1.IPhoneS"))
            return new IPhoneS();
        return null;
    }
}
