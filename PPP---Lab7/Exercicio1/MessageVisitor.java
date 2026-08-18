package Exercicio1;

class MessageVisitor implements VeiculoVisitor {
    @Override
    public void visit(Carro carro) {
        System.out.println("Carro: “favor atualizar dados do IPVA”");
    }

    @Override
    public void visit(Onibus onibus) {
        System.out.println("Ônibus: “atenção para atualização das licenças”");
    }

    @Override
    public void visit(Bicicleta bicicleta) {
        System.out.println("Bicicleta: “comemore no parque o dia do ciclismo”");
    }
}
