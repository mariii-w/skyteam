package hochschule.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlapTest {

    private Flap flap;
    private Airplane airplane;

    @BeforeEach
    void setUp() {
        flap = new Flap();
        airplane = new Airplane();
    }

    @Test
    void testInitialFlapsStatus() {
        assertArrayEquals(new boolean[]{false, false, false, false}, flap.getFlapsStatus(), "All flaps should be false initially.");
    }

    @Test
    void testDeployFlap1() {
        flap.deployFlaps(1, airplane, 0);
        assertTrue(flap.getFlapsStatus()[0]);
    }

    @Test
    void testDeployFlap1AlreadyDeployed() {
        flap.deployFlaps(1, airplane, 0);
        flap.deployFlaps(1, airplane, 0); // Deploy again
        assertTrue(flap.getFlapsStatus()[0]);
    }

    @Test
    void testDeployFlap2WithoutFlap1() {
        flap.deployFlaps(2, airplane, 1);
        assertFalse(flap.getFlapsStatus()[1]);
    }

    @Test
    void testDeployFlap2WithFlap1() {
        flap.deployFlaps(1, airplane, 0);
        flap.deployFlaps(2, airplane, 1);
        assertTrue(flap.getFlapsStatus()[0]);
        assertTrue(flap.getFlapsStatus()[1]);
    }

    @Test
    void testDeployFlap3WithoutFlap2() {
        flap.deployFlaps(1, airplane, 0);
        flap.deployFlaps(4, airplane, 2);
        assertFalse(flap.getFlapsStatus()[2]);
    }

    @Test
    void testDeployFlap3WithFlap2() {
        flap.deployFlaps(1, airplane, 0);
        flap.deployFlaps(2, airplane, 1);
        flap.deployFlaps(4, airplane, 2);
        assertTrue(flap.getFlapsStatus()[2]);
    }

    @Test
    void testDeployFlap4WithoutFlap3() {
        flap.deployFlaps(1, airplane, 0);
        flap.deployFlaps(2, airplane, 1);
        flap.deployFlaps(5, airplane, 3);
        assertFalse(flap.getFlapsStatus()[3]);
    }

    @Test
    void testDeployFlap4WithFlap3() {
        flap.deployFlaps(1, airplane, 0);
        flap.deployFlaps(2, airplane, 1);
        flap.deployFlaps(4, airplane, 2);
        flap.deployFlaps(5, airplane, 3);
        assertTrue(flap.getFlapsStatus()[3]);
    }

}