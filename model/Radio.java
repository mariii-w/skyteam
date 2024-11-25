package model;

import java.util.ArrayList;

public class Radio {
    private boolean[] fields;
    private ArrayList<Integer> planesOnTrack;

    public Radio(int numFields){
        fields=new boolean[numFields];

        for (int i = 0; i < numFields; i++) {
            fields[i] = false;
        }

        planesOnTrack= new ArrayList<>();

        planesOnTrack.add(0);  //7 fields to airport, each index is position and contains the number of planes on it, this is the original game track
        planesOnTrack.add(0);
        planesOnTrack.add(1);
        planesOnTrack.add(2);
        planesOnTrack.add(1);
        planesOnTrack.add(3);
        planesOnTrack.add(2);
    }


    public void useRadio(int currentPosition, int diceValue, int chosenField){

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
            removePlane(targetPosition);
        }

        
    }

    public void removePlane(int position){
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

    //getters
    public ArrayList<Integer> getPlanesOnTrack(){
        return planesOnTrack;
    }
}
