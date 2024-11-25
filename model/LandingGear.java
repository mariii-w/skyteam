package model;

public class LandingGear{

    private boolean [] landingGearStatus;

    public LandingGear(){
        landingGearStatus = new boolean[3];
    }

    public void deployLandingGear(int pilotInput, Airplane airplane) {
        if (!landingGearStatus[0] && (pilotInput == 1 || pilotInput == 2)) {
            landingGearStatus[0] = true;
            airplane.getEngine().shiftBlueMarker();
        } else if (!landingGearStatus[1] && (pilotInput == 3 || pilotInput == 4)) {
            landingGearStatus[1] = true;
            airplane.getEngine().shiftBlueMarker();
        } else if (!landingGearStatus[2] && (pilotInput == 5 || pilotInput == 6)) {
            landingGearStatus[2] = true;
            airplane.getEngine().shiftBlueMarker();
        }
    }

    public boolean[] getLandingGearStatus(){
        return landingGearStatus;
    }

    public void setLandingGearStatus(boolean[] landingGearStatus){
        this.landingGearStatus=landingGearStatus;
    }
}