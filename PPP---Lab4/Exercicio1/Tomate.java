package Exercicio1;

public class Tomate extends PizzaDecorator {
    public Tomate(Pizza pizza) { 
        super(pizza); 
    }
    
    public String getDescricao() { 
        return pizza.getDescricao() + ", Tomate";
    }
    
    public double getCusto() { 
        return pizza.getCusto() + 2.50; 
    }
}