package hochschule.model;

import java.util.ArrayList;

public class Radio {
    private boolean[] fields;
    
    public Radio(int numFields){
        fields=new boolean[numFields];

        for (int i = 0; i < numFields; i++) {
            fields[i] = false;
        }
    }


    public void useRadio(int currentPosition, int diceValue, int chosenField, ArrayList<Integer> planesOnTrack){

        int targetPosition = currentPosition + diceValue;

        if(targetPosition > 6){
            targetPosition = 6;
        }

        if(fields[chosenField]){
            System.out.println("Field " +  chosenField + " is already filled. ");
        }
        else{
            fields[chosenField]=true;
            System.out.println("Field " + chosenField + " is now filled.");
            removePlane(targetPosition, planesOnTrack);
        }
   
    }

    public void removePlane(int position, ArrayList<Integer> planesOnTrack){
        if(planesOnTrack.get(position) > 0){
            planesOnTrack.set(position, planesOnTrack.get(position)-1);
            System.out.println("Plane removed from field " + position); //track has 7 fields..
        }
        else{
            System.out.println("No planes at field " + position + " to remove.");
        }

        System.out.println("Current Track: " + planesOnTrack);
    }


    public void resetFields(){           //when we switch to next round
        for(int i=0; i < fields.length;i++){
            fields[i]=false;
        }
    }
   
}
