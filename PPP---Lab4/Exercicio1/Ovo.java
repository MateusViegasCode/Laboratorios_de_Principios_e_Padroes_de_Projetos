package Exercicio1;

public class Ovo extends PizzaDecorator {
    public Ovo(Pizza pizza) { 
        super(pizza); 
    }
    
    public String getDescricao() { 
        return pizza.getDescricao() + ", Ovo";
    }
    
    public double getCusto() { 
        return pizza.getCusto() + 3.00; 
    }
}