package Exercicio1;

import java.util.ArrayList;
import java.util.List;

public class MainQuestao1 {
    public static void main(String[] args) {
        List<Veiculo> frota = new ArrayList<>();
        frota.add(new Carro("Preto", "Honda", "Civic"));
        frota.add(new Bicicleta("Vermelha"));
        frota.add(new Onibus(40, 2018));

        VeiculoVisitor printVisitor = new PrintVisitor();
        VeiculoVisitor messageVisitor = new MessageVisitor();

            for (Veiculo veiculo : frota) {
            veiculo.accept(printVisitor);
        }

        for (Veiculo veiculo : frota) {
            veiculo.accept(messageVisitor);
        }
    }
}