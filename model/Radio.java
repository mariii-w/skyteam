package model;

import java.util.ArrayList;

public class Radio {
    private ArrayList<Integer> planesOnTrack;

    public Radio(){
        planesOnTrack= new ArrayList<>();

        planesOnTrack.add(0);  //7 fields to airport, each index is position and contains the number of planes on it
        planesOnTrack.add(0);
        planesOnTrack.add(1);
        planesOnTrack.add(2);
        planesOnTrack.add(1);
        planesOnTrack.add(3);
        planesOnTrack.add(2);
    }

    public void useRadio(int currentPosition, int diceValue){

        int targetPosition = currentPosition + diceValue;

        if(targetPosition > 6){
            targetPosition = 6;
        }

        removePlane(targetPosition);
    }

    public void removePlane(int position){
        if(planesOnTrack.get(position) > 0){
            planesOnTrack.set(position, planesOnTrack.get(position)-1);
            System.out.println("Plane remove from field " + position);
        }
        else{
            System.out.println("No planes at field " + position + " to remove.");
        }

        System.out.println("Current Track: " + planesOnTrack);
    }
}
