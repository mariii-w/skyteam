package model;
public class Token {
    private String type;
    private int quantity;

    public Token(String type, int quantity){
        this.type=type;
        this.quantity = quantity;
    }

    public void useCoffeeToken(Dice dice){
        if(quantity> 0){
            dice.modifyValue();
            quantity--;
            System.out.println("You used one of the Coffee Tokens.");
        }
    }

    public void useRerollToken(){
        
    }

    //setters & getters
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }

    public int getQuantity(){
        return quantity;
    }
}
