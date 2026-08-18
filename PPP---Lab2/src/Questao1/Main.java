package Questao1;

public class Main {
    public static void main(String[] args){
        FabricanteCelular samsung = Samsung.getInstance();
        FabricanteCelular apple =  Apple.getInstance();

        Celular s20 = samsung.constroiCelular("Questao1.Galaxy20");
        Celular Ix = apple.constroiCelular("Questao1.IPhoneX");

        if(s20 != null){
            s20.fazLigacao();
            s20.tiraFoto();
        }
        if(Ix != null){
            Ix.fazLigacao();
            Ix.tiraFoto();
        }
    }
}
