
class Game{
    public static String checkWinCondition(Airplane airplane, Player pilot, Player coPilot){
        if(airplane.distanceToAirport!=0){
            return "You lose. You didn't reach the airport.";
        }
        if(airplane.tilt == 0){
            return "You lose. Plane spinned.";
        }
        for(boolean gear: airplane.landingGears){
            if(!gear){
                return "You lose. Landing gears not fully deployed.";
            }
        }
        for(boolean flap: airplane.flaps){
            if(!flap){
                return "You lose. Flaps not fully deployed.";
            }
        }

        int engineSum=pilot.diceRounds[6].values[0] + pilot.diceRounds[6].values[0];

        if(engineSum < airplane.redMarker){
            return "You lose. Brake control failed.";
        }

        return "Congrats. You win!!:=)";

    }
    public static void main(String[] args) {
        Airplane airplane=new Airplane();
        Player pilot= new Player();
        Player coPilot= new Player();
    }
}

class Dice{
    int[] values=new int[4];

    public Dice(){
        for(int i=0;i<4;i++){
            values[i]=(int)(Math.random()*6)+1;
        }
    }
}

class Player{
    Dice[] diceRounds=new Dice[7];
    public Player(){
        for(int i=0;i<diceRounds.length;i++){
            diceRounds[i]=new Dice();
    }
}

   
}
class Airplane{
    //example
    int altitude=6000;
    int tilt=3;
    int distanceToAirport=6;
    int redMarker=12;
    boolean[] landingGears=new boolean[3];
    boolean[] flaps=new boolean[4];
    
}