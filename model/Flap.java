package model;
public class Flap{
    private boolean[] flapsStatus;

    public Flap(){
        flapsStatus = new boolean[4];
    }

    public void deployFlaps(int coPilotInput, Airplane airplane){
        if(coPilotInput == 1 || coPilotInput == 2){
            if (!flapsStatus[0]){
                flapsStatus[0] = true;
                airplane.getEngine().shiftOrangeMarker();
                System.out.println("Flap 1 is now deployed.");
                System.out.println("Drag increased by 1 unit.");
            } else {
                System.out.println("Flap 1 is already deployed");
            }
        } else if (coPilotInput == 2 || coPilotInput == 3) {
            if (!flapsStatus[0]) {
                System.out.println("Flap 1 should be deployed first");
            } else if (!flapsStatus[1]) {
                flapsStatus[1] = true;
                airplane.getEngine().shiftOrangeMarker();
                System.out.println("Flap 2 is now deployed.");
                System.out.println("Drag increased by 1 unit.");
            } else {
                System.out.println("Flap 2 is already deployed");
            }
        } else if(coPilotInput == 4 || coPilotInput == 5) {
            if (!flapsStatus[1]) {
                System.out.println("Flap 2 should be deployed first");
            } else if (!flapsStatus[2]) {
                flapsStatus[2] = true;
                airplane.getEngine().shiftOrangeMarker();
                System.out.println("Flap 3 is now deployed.");
                System.out.println("Drag increased by 1 unit.");
            } else {
                System.out.println("Flap 3 is already deployed");
            }
        } else if(coPilotInput == 5 || coPilotInput == 6) {
            if (!flapsStatus[2]) {
                System.out.println("Flap 3 should be deployed first");
            } else if (!flapsStatus[3]) {
                flapsStatus[3] = true;
                airplane.getEngine().shiftOrangeMarker();
                System.out.println("Flap 4 is now deployed.");
                System.out.println("Drag increased by 1 unit.");
            } else {
                System.out.println("Flap 4 is already deployed");
            }
        }
    }

    public boolean[] getFlapsStatus(){
        return flapsStatus;
    }
}