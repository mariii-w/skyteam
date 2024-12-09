package hochschule.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
                }
        );

    }
}