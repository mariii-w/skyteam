import java.util.Arrays;
import java.util.Random;

class Main {

    static int currentAxis = 3;
    static int engineLeft = 4;
    static int engineRight = 8;
    static int distanceToAirport = 6;
    static int [] runwayTraffic = {0,3,2,2,2,0,0};
    static boolean landingGear1 = false;
    static boolean landingGear2 = false;
    static boolean landingGear3 = false;
    static boolean flap1 = false;
    static boolean flap2 = false;
    static boolean flap3 = false;
    static boolean flap4 = false;
    static boolean brakeLevel1 = false;
    static boolean brakeLevel2 = false;
    static boolean brakeLevel3 = false;
    static int brakeLever = 0;
    static int currentCoffeeToken=0;
    static int currentDiceValue;
    static int currentRellToken=2;

    public static int roll(){
        Random random = new Random();
        currentDiceValue = random.nextInt(6)+1;
        return currentDiceValue;
    }

    public static int planeTilt(int pilot, int coPilot, int num) {
        int currentPosition = num;
        if(pilot > coPilot){
            currentPosition --;
        } else if (pilot < coPilot) {
            currentPosition ++;
        }

        if (currentPosition < 1 || currentPosition > 5) {
            return 0;
        }

        return currentPosition;
    }

    public static int engineControl(int pilot, int coPilot, int left, int right){
        int diceSum = pilot + coPilot;

        if (diceSum > right){
            distanceToAirport -= 2;
        } else if(diceSum >= left && diceSum <= right){
            distanceToAirport --;
        }

        return distanceToAirport;
    }

    public static void radio(int num){
        int inverted = distanceToAirport + 1 - num;
        if(inverted > 0 && runwayTraffic[inverted] > 0){
            runwayTraffic[inverted] --;
        }
    }

    public static void landingGear(int pilot){
        if (landingGear1 == false && (pilot == 1 || pilot == 2)) {
            landingGear1 = true;
            engineLeft++;
        } else if (landingGear2 == false && (pilot == 3 || pilot == 4)) {
            landingGear2 = true;
            engineLeft++;
        } else if (landingGear3 == false && (pilot == 5 || pilot == 6)) {
            landingGear3 = true;
            engineLeft++;
        }
    }

    public static void flaps(int coPilot){
        if(flap1 == false && (coPilot == 1 || coPilot == 2)) {
            flap1 = true;
            engineRight++;
        }
        if(flap1 == true && flap2 == false && (coPilot == 2 || coPilot == 3)) {
            flap2 = true;
            engineRight++;
        }
        if(flap2 == true && flap3 == false && (coPilot == 4 || coPilot == 5)) {
            flap3 = true;
            engineRight++;
        }
        if(flap3 == true && flap4 == false && (coPilot == 5 || coPilot == 6)) {
            flap4 = true;
            engineRight++;
        }
    }

    public static void brake(int pilot){
        if (brakeLevel1 == false && pilot == 2) {
            brakeLevel1 = true;
            brakeLever = pilot;
        } else if (brakeLevel1 == true && brakeLevel2 == false && pilot == 4) {
            brakeLevel2 = true;
            brakeLever = pilot;
        } else if (brakeLevel2 == true && brakeLevel3 == false && pilot == 6) {
            brakeLevel3 = true;
            brakeLever = pilot;
        }
    }

    public static int usingCoffeeToken(String decision){

        if(currentCoffeeToken>0 && decision.equals("add") && currentDiceValue>1 && currentDiceValue<6){
            currentDiceValue++;
            currentCoffeeToken--;
        } else if(currentCoffeeToken>0 && decision.equals("sub") && currentDiceValue>1 && currentDiceValue<6){
            currentDiceValue--;
            currentCoffeeToken--;
        }
        return currentDiceValue;
    }
    public static int concentration(){
        if(currentCoffeeToken <3){
            currentCoffeeToken++;
        }
        return currentCoffeeToken;
    }
    public static int reroll(){

        if(currentRellToken>0){
            currentDiceValue= roll();
            currentRellToken--;
        }
        return currentDiceValue;
    }
    public static void main(String[] args) {

        int axis = planeTilt(3,4,currentAxis);
        if (axis == 0){
            System.out.println("GAME OVER // Plane spinned");
        }

        int approachDistance = engineControl(5, 4, engineLeft, engineRight);
        if (runwayTraffic[approachDistance + 1] == 0 && distanceToAirport != 0) {
            System.out.println("Distance to Airport : " + distanceToAirport);
        }

        radio(3);
        System.out.println(Arrays.toString(runwayTraffic));

    }
}
