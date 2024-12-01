package hochschule.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class BrakeTest {

    private Brake brake;
    @BeforeEach
    void setUp() {
        brake = new Brake();
    }

    @Test
    void testInitialValues() {
        assertEquals(0, brake.getRedMarker());
        assertArrayEquals(new boolean[]{false, false, false}, brake.getBrakeStatus());
    }

    @Test
    void testDeployBrakeField1() {
        brake.deployBrakes(2);
        assertTrue(brake.getBrakeStatus()[0]);
        assertEquals(2, brake.getRedMarker());
    }

    @Test
    void testDeployBrakeField2WithoutField1() {
        brake.deployBrakes(4);
        assertFalse(brake.getBrakeStatus()[1]);
        assertEquals(0, brake.getRedMarker());
    }

    @Test
    void testDeployBrakeField2WithField1() {
        brake.deployBrakes(2);
        brake.deployBrakes(4);
        assertTrue(brake.getBrakeStatus()[0]);
        assertTrue(brake.getBrakeStatus()[1]);
        assertEquals(4, brake.getRedMarker());
    }

    @Test
    void testDeployBrakeField3WithoutField2() {
        brake.deployBrakes(2);
        brake.deployBrakes(6);
        assertFalse(brake.getBrakeStatus()[2]);
        assertEquals(2, brake.getRedMarker());
    }

    @Test
    void testDeployBrakeField3WithField2() {
        brake.deployBrakes(2);
        brake.deployBrakes(4);
        brake.deployBrakes(6);
        assertTrue(brake.getBrakeStatus()[0]);
        assertTrue(brake.getBrakeStatus()[1]);
        assertTrue(brake.getBrakeStatus()[2]);
        assertEquals(6, brake.getRedMarker());
    }

    @Test
    void testDeployBrakeField1Twice() {
        brake.deployBrakes(2);
        brake.deployBrakes(2);
        assertTrue(brake.getBrakeStatus()[0]);
        assertEquals(2, brake.getRedMarker());
    }

    @Test
    void testDeployBrakeInvalidInput() {
        brake.deployBrakes(5);
        assertArrayEquals(new boolean[]{false, false, false}, brake.getBrakeStatus(), "No brake fields should be deployed for invalid input.");
        assertEquals(0, brake.getRedMarker());
    }

    @Test
    void testSetRedMarker() {
        assertAll(
                () -> {
                    brake.setRedMarker(4);
                    assertEquals(4, brake.getRedMarker());
                },
                () -> {
                    brake.setRedMarker(2);
                    assertEquals(2, brake.getRedMarker());
                },
                () -> {
                    brake.setRedMarker(6);
                    assertEquals(6, brake.getRedMarker());
                },
                () -> assertThrows(IllegalArgumentException.class, () -> brake.setRedMarker(1)),
                () -> assertThrows(IllegalArgumentException.class, () -> brake.setRedMarker(7))
        );

    }
}