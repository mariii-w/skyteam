package model;
public class Token {
    private String type;
    private int quantity;

    public Token(String type, int quantity){
        this.type=type;
        this.quantity = quantity;
    }

    public void useToken(){

    }

    public void removeToken(){
        
    }

    //setters & getters
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }

    public int getQuantity(){
        return quantity;
    }
}
