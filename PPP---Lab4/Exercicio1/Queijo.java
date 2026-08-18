package Exercicio1;

public class Queijo extends PizzaDecorator {
    public Queijo(Pizza pizza) { 
        super(pizza); 
    }
    
    public String getDescricao() { 
        return pizza.getDescricao() + ", Queijo";
    }
    
    public double getCusto() { 
        return pizza.getCusto() + 4.00; 
    }
}