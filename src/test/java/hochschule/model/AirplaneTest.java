package hochschule.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class AirplaneTest {
    private Airplane airplane;

    @BeforeEach
    void setUp(){
        airplane = new Airplane();
    }

    @Test
    void testAdjustSpeed(){
        assertAll(
                ()->{
                    assertEquals(0,airplane.getEngine().getSpeed());
                    assertEquals(0,airplane.getEngine().getCurrentPosition());
                    assertEquals(4,airplane.getEngine().getBlueMarker());
                    assertEquals(8,airplane.getEngine().getOrangeMarker());
                    airplane.getEngine().placeCoPilotDice(3);
                    airplane.getEngine().placePilotDice(4);
                    airplane.adjustSpeed();
                    assertEquals(7,airplane.getEngine().getSpeed());
                    assertEquals(1,airplane.getEngine().getCurrentPosition());
                },
                ()->{
                    airplane.getEngine().resetFields();
                    airplane.getAxis().resetFields();
                    //assertEquals(0,airplane.getEngine().getSpeed());
                    airplane.getEngine().placeCoPilotDice(6);
                    airplane.getEngine().placePilotDice(6);
                    airplane.adjustSpeed();
                    assertEquals(12,airplane.getEngine().getSpeed());
                    assertEquals(1,airplane.getEngine().getCurrentPosition());
                }
        );

    }
    @Test
    void testAdjustAxis(){
        assertAll(
                ()->{
                    assertEquals(3,airplane.getAxis().getCurrentTilt());
                    airplane.getAxis().placeCoPilotDice(3);
                    airplane.getAxis().placePilotDice(4);
                    airplane.adjustTilt();
                    assertEquals(2,airplane.getAxis().getCurrentTilt());
                },
                ()->{
                    airplane.getAxis().resetFields();
                    airplane.getAxis().placeCoPilotDice(3);
                    airplane.getAxis().placePilotDice(4);
                    airplane.adjustTilt();
                    assertEquals(1,airplane.getAxis().getCurrentTilt());
                },
                ()->{
                    airplane.getAxis().resetFields();
                    airplane.getAxis().placeCoPilotDice(3);
                    airplane.getAxis().placePilotDice(4);
                    airplane.adjustTilt();
                    assertEquals(-1,airplane.getAxis().getCurrentTilt());
                }
        );
    }

    @Test
    void testCheckAirplaneConditionForAxis(){
        assertAll(
                ()->{
                    airplane.getAxis().placeCoPilotDice(3);
                    airplane.getAxis().placePilotDice(4);
                    airplane.adjustTilt();
                    airplane.getEngine().placePilotDice(1);
                    airplane.getEngine().placeCoPilotDice(1);
                    airplane.adjustSpeed();
                    assertTrue(airplane.checkAirplaneConditions());
                },
                ()->{
                    airplane.getAxis().resetFields();
                    airplane.getEngine().resetFields();
                    airplane.getAxis().placeCoPilotDice(3);
                    airplane.getAxis().placePilotDice(4);
                    airplane.adjustTilt();
                    airplane.getEngine().placePilotDice(1);
                    airplane.getEngine().placeCoPilotDice(1);
                    airplane.adjustSpeed();
                    assertTrue(airplane.checkAirplaneConditions());
                },
                ()->{
                    airplane.getAxis().resetFields();
                    airplane.getEngine().resetFields();
                    airplane.getAxis().placeCoPilotDice(3);
                    airplane.getAxis().placePilotDice(4);
                    airplane.adjustTilt();
                    airplane.getEngine().placePilotDice(1);
                    airplane.getEngine().placeCoPilotDice(1);
                    airplane.adjustSpeed();
                    assertFalse(airplane.checkAirplaneConditions());
                }
        );

    }
    // when I ran the test case for checking round condition to win for axis and engine
    // I have found out that a round when the pilot and copilot place the dice
    // it will generate the speed by adjusting speed method and update the current position based on that speed
    // but when I ran the test case, I realized that with that speed, it made the move and changed the current position until it crashed
    // so I changed a lil to the method updatePostion in Engine class to fixed this bug

    @Test
    void testCheckAirplaneConditionForEngine(){
        assertAll(
                ()->{
                    airplane.getAxis().setCurrentTilt(3);
                    airplane.getEngine().placeCoPilotDice(3);
                    airplane.getEngine().placePilotDice(4);
                    airplane.adjustSpeed();
                    assertTrue(airplane.checkAirplaneConditions());
                },
                ()->{
                    airplane.getPlanesOnTrack().set(2,0);
                    airplane.getAxis().setCurrentTilt(3);
                    airplane.getEngine().placeCoPilotDice(3);
                    airplane.getEngine().placePilotDice(3);
                    airplane.adjustSpeed();
                    assertTrue(airplane.checkAirplaneConditions());
                },
                ()->{
                    airplane.getPlanesOnTrack().set(2,0);
                    airplane.getAxis().setCurrentTilt(-1);
                    airplane.getEngine().placeCoPilotDice(3);
                    airplane.getEngine().placePilotDice(3);
                    airplane.adjustSpeed();
                    assertFalse(airplane.checkAirplaneConditions());
                }
        );
    }
    @Test
    void testGetEngine(){
        airplane.getEngine();
        assertEquals(0,airplane.getEngine().getSpeed());
        assertEquals(0,airplane.getEngine().getCurrentPosition());
        assertEquals(4,airplane.getEngine().getBlueMarker());
        assertEquals(8,airplane.getEngine().getOrangeMarker());
    }

    @Test

    void testGetAxis(){
        airplane.getAxis();
        assertEquals(3,airplane.getAxis().getCurrentTilt());
    }

    @Test
    void testGetFlaps(){
        airplane.getFlaps();
        assertFalse(airplane.getFlaps().getFlapsFields().isEmpty());
    }

    @Test
    void testGetLandingGear(){
        airplane.getLandingGears();
        assertFalse(airplane.getLandingGears().getLandingGearFields().isEmpty());
    }

    @Test
    void testGetPlanesOnTrack(){
        ArrayList<Integer> planesOnTrack= new ArrayList<Integer>();
        planesOnTrack.add(0);  //7 fields to airport, each index is position and contains the number of planes on it, this is the original game track
        planesOnTrack.add(0);
        planesOnTrack.add(1);
        planesOnTrack.add(2);
        planesOnTrack.add(1);
        planesOnTrack.add(3);
        planesOnTrack.add(2);
        assertEquals(planesOnTrack,airplane.getPlanesOnTrack());
    }

    @Test
    void testGetConcentration(){
        airplane.getConcentration();
        assertFalse(airplane.getConcentration().getCoffeeFields().isEmpty());
    }

    @Test
    void testGetBrake(){
        assertEquals(0,airplane.getBrakes().getRedMarker());
        assertFalse(airplane.getBrakes().getBrakeFields().isEmpty());
    }
    @Test
    void testGetAltitude(){
        assertEquals(6000,airplane.getAltitude().getAltitudeValue());
        assertEquals(1,airplane.getAltitude().getRerollToken().getQuantity());
    }

    @Test
    void testFillTheCoffeeField(){
        airplane.fillCoffeeFields(3);
        assertTrue(airplane.getConcentration().getCoffeeFields().get(0).isFilled());
    }

    @Test
    void testDeployBrakes(){
        assertAll(
                ()->{
                    airplane.deployBrakes(3);
                    assertEquals(0,airplane.getBrakes().getRedMarker());
                },
                ()->{
                    airplane.deployBrakes(4);
                    assertEquals(0,airplane.getBrakes().getRedMarker());
                },
                ()->{
                    airplane.deployBrakes(2);
                    assertEquals(2,airplane.getBrakes().getRedMarker());
                },
                ()->{
                    airplane.deployBrakes(4);
                    assertEquals(4,airplane.getBrakes().getRedMarker());
                },
                ()->{
                    airplane.deployBrakes(6);
                    assertEquals(6,airplane.getBrakes().getRedMarker());
                },
                ()->{
                    airplane.deployBrakes(6);
                    assertEquals(6,airplane.getBrakes().getRedMarker());
                }
        );
    }

    @Test
    void testDeployFlaps(){
        assertAll(
                ()->{
                    airplane.deployFlaps(3,2);
                    assertEquals(8,airplane.getEngine().getOrangeMarker());
                },
                ()->{
                    airplane.deployFlaps(3,1);
                    assertEquals(8,airplane.getEngine().getOrangeMarker());
                },
                ()->{
                    airplane.deployFlaps(2,1);
                    assertEquals(9,airplane.getEngine().getOrangeMarker());
                },
                ()->{
                    airplane.deployFlaps(2,2);
                    assertEquals(10,airplane.getEngine().getOrangeMarker());
                },
                ()->{
                    airplane.deployFlaps(4,3);
                    assertEquals(11,airplane.getEngine().getOrangeMarker());
                },
                ()->{
                    airplane.deployFlaps(5,4);
                    assertEquals(12,airplane.getEngine().getOrangeMarker());
                },
                ()->{
                    airplane.deployFlaps(5,4);
                    assertEquals(12,airplane.getEngine().getOrangeMarker());
                }
        );
    }
    @Test
    void testDeployLandingGears(){
        assertAll(
                ()->{
                    airplane.deployLandingGear(3,2);
                    assertEquals(5,airplane.getEngine().getBlueMarker());
                },
                ()->{
                    airplane.deployLandingGear(3,1);
                    assertEquals(5,airplane.getEngine().getBlueMarker());
                },
                ()->{
                    airplane.deployLandingGear(2,1);
                    assertEquals(6,airplane.getEngine().getBlueMarker());
                },
                ()->{
                    airplane.deployLandingGear(5,3);
                    assertEquals(7,airplane.getEngine().getBlueMarker());
                },
                ()->{
                    airplane.deployLandingGear(5,3);
                    assertEquals(7,airplane.getEngine().getBlueMarker());
                }
        );
    }


}