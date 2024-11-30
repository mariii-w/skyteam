package hochschule.model;

public class LandingGear{

    private boolean [] landingGearStatus;

    public LandingGear(){
        landingGearStatus = new boolean[3];
    }

    public void deployLandingGear(int pilotInput, Airplane airplane) {
        if (pilotInput == 1 || pilotInput == 2) {
            if (!landingGearStatus[0]) {
                landingGearStatus[0] = true;
                airplane.getEngine().shiftBlueMarker();
            } else {
                System.out.println("Landing gear field 1 is already occupied.");
            }
        } else if (pilotInput == 3 || pilotInput == 4) {
            if (!landingGearStatus[1]) {
                landingGearStatus[1] = true;
                airplane.getEngine().shiftBlueMarker();
            } else {
                System.out.println("Landing gear field 2 is already occupied.");
            }
        } else if (pilotInput == 5 || pilotInput == 6) {
            if (!landingGearStatus[2]) {
                landingGearStatus[2] = true;
                airplane.getEngine().shiftBlueMarker();
            } else {
                System.out.println("Landing gear field 3 is already occupied.");
            }
        }
    }

    public boolean[] getLandingGearStatus(){
        return landingGearStatus;
    }
}