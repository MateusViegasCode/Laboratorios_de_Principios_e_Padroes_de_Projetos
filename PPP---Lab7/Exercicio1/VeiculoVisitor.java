package Exercicio1;

interface VeiculoVisitor {
    void visit(Carro carro);

    void visit(Onibus onibus);

    void visit(Bicicleta bicicleta);
}
