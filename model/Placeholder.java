package model;

// Maybe we can use this class to initialise each component like engine, flaps, gears etc. and then target respective slot
// by making those slots arraylists instead of arrays. Although we can also work with arrays here. Just target it using int.
// we can further use that int in an argument.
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
