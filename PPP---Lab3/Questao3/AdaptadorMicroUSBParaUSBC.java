package Questao3;

class AdaptadorMicroUSBParaUSBC implements EntradaUSBC {
    private CarregadorMicroUSB carregadorAntigo;

    public AdaptadorMicroUSBParaUSBC(CarregadorMicroUSB carregadorAntigo) {
        this.carregadorAntigo = carregadorAntigo;
    }

    @Override
    public void conectarUSBC() {
        System.out.println("Convertendo");
        carregadorAntigo.conectarMicroUSB();
    }
}