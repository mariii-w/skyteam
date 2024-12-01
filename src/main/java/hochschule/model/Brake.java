package hochschule.model;
public class Brake {
    private int redMarker;
    private boolean [] brakeStatus;

    public Brake(){
        redMarker = 0;
        brakeStatus = new boolean[3];
    }

    public void deployBrakes(int pilotInput){
        if (pilotInput == 2) {
            if (!brakeStatus[0]) {
                brakeStatus[0] = true;
                redMarker = pilotInput;
                System.out.println("Brake field 1 is now deployed.");
            } else {
                System.out.println("Brake field 1 is already occupied.");
            }
        } else if (pilotInput == 4) {
            if (!brakeStatus[0]) {
                System.out.println("Brake field 1 must be deployed first before deploying brake field 2.");
            } else if (!brakeStatus[1]) {
                brakeStatus[1] = true;
                redMarker = pilotInput;
                System.out.println("Brake field 2 is now deployed.");
            } else {
                System.out.println("Brake field 2 is already occupied.");
            }
        } else if (pilotInput == 6) {
            if (!brakeStatus[0] || !brakeStatus[1]) {
                System.out.println("Both Brake field 1 and Brake field 2 must be deployed first before deploying brake field 3.");
            } else if (!brakeStatus[2]) {
                brakeStatus[2] = true;
                redMarker = pilotInput;
                System.out.println("Brake field 3 is now deployed.");
            } else {
                System.out.println("Brake field 3 is already occupied.");
            }
        } else {
            System.out.println("Invalid input for brake deployment. Please choose from 2, 4, or 6.");
        }
    }
    
    public void setRedMarker(int redMarker){
        if (redMarker > 1 && redMarker < 7) {
            this.redMarker = redMarker;
        } else {
            throw new IllegalArgumentException("Not a valid input");
        }
    }

    public boolean[] getBrakeStatus(){
        return brakeStatus;
    }

    public int getRedMarker(){
        return redMarker;
    }
}
