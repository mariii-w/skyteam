package hochschule.model;

// I'm leaving it in case we need it (testing doesn't work with current setup) but rn we are not using it
public class Placeholder {
    public String name;
    public String requiredRole;
    public int[] requiredDiceValue;
    public int[] placedDice;

    public Placeholder(String name, String requiredRole, int[] requiredDiceValue, int[] placedDice) {
        this.name = name;
        this.requiredRole = requiredRole;
        this.requiredDiceValue = requiredDiceValue;
        this.placedDice = new int[]{-1, -1,-1};
    }


}
