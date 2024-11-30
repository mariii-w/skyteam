package hochschule.model;
class CoffeeManager{
    private boolean[] coffeeFields;

    CoffeeManager(){
        coffeeFields=new boolean[3];
    }
    
    public void fillCoffeeFields(){
        for (int i = 0; i < coffeeFields.length; i++) {
            if (!coffeeFields[i]) { 
                coffeeFields[i] = true; 
                System.out.println("Coffee field " + (i + 1) + " is now filled.");
                return; 
            }
        }
    }
    public boolean[] getCoffeeFields(){
        return coffeeFields;
    }
    
}