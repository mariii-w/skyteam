package hochschule.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TokenTest {

    private Dice dice;
    private Airplane airplane;
    private ArrayList<Dice> selectedDices;
    private Token rerollToken;
    private Token coffeeToken;

    @BeforeEach
    void setUp() {

        dice = new Dice();
        dice.rollDice();
        airplane = new Airplane();
        selectedDices = new ArrayList<Dice>();
        rerollToken = new Token("reroll", 2);
        coffeeToken = new  Token("coffee",3);

    }

    @Test
    void testUseCoffeeToken() {
        assertAll(
                () -> {

                    //set up that coffee fields are filled
                    airplane.getConcentration().getCoffeeFields().get(0).setFilled(true);
                    airplane.getConcentration().getCoffeeFields().get(1).setFilled(true);
                    airplane.getConcentration().getCoffeeFields().get(2).setFilled(true);

                    // check if 3 coffee fields has been filled or not
                    assertTrue(airplane.getConcentration().getCoffeeFields().get(0).isFilled());
                    assertTrue(airplane.getConcentration().getCoffeeFields().get(1).isFilled());
                    assertTrue(airplane.getConcentration().getCoffeeFields().get(2).isFilled());

                    // check if we have correct number of coffee tokens corresponding with the filled fields
                    assertEquals(3, coffeeToken.getQuantity());
                    // set up the input
                    String simulatedInput = "0\nincrease";
                    InputStream in = new ByteArrayInputStream(simulatedInput.getBytes());
                    System.setIn(in);

                    coffeeToken.useCoffeeToken(dice, airplane);

                    // check remaining coffee tokens after being used
                    assertEquals(2, coffeeToken.getQuantity());
                }
        );
    }

    @Test
    void testUseRerollToken() {
        assertAll(
                () -> {

                    //set up when selectedDices are 4
                    for (int i = 0; i < 4; i++) {
                        Dice dice = new Dice();
                        dice.rollDice();
                        dice.unassign();  //so each dice is marked as unassigned(not placed initially)
                        selectedDices.add(dice);
                    }
                    rerollToken.useRerollToken(selectedDices);
                    assertEquals(1, rerollToken.getQuantity());

                    },
                ()->{ // use all the reroll Token

                    //set up when selectedDices are 3
                    for (int i = 0; i < 3; i++) {
                        Dice dice = new Dice();
                        dice.rollDice();
                        dice.unassign();  //so each dice is marked as unassigned(not placed initially)
                        selectedDices.add(dice);
                    }
                    rerollToken.useRerollToken(selectedDices);
                    assertEquals(0, rerollToken.getQuantity());
                    },
                ()->{ // no more left to use
                    for (int i = 0; i < 2; i++) {
                        Dice dice = new Dice();
                        dice.rollDice();
                        dice.unassign();  //so each dice is marked as unassigned(not placed initially)
                        selectedDices.add(dice);
                    }
                    rerollToken.useRerollToken(selectedDices);
                    assertEquals(0, rerollToken.getQuantity());
                }

        );

    }

    @Test
    void testInvalidSelectedDicesToUseRerollToken(){

        rerollToken.useRerollToken(selectedDices);
        assertEquals(2,rerollToken.getQuantity());

    }

    @Test
    void testGetQuantity(){
        coffeeToken.getQuantity();
        rerollToken.getQuantity();
        assertEquals(3,coffeeToken.getQuantity());
        assertEquals(2,rerollToken.getQuantity());
    }

    @Test
    void testSetQuantity(){
        coffeeToken.setQuantity(2);
        rerollToken.setQuantity(3);
        assertEquals(2,coffeeToken.getQuantity());
        assertEquals(3,rerollToken.getQuantity());
    }

    @Test
    void testGetType(){
        coffeeToken.getType();
        rerollToken.getType();
        assertEquals("coffee",coffeeToken.getType());
        assertEquals("reroll",rerollToken.getType());
    }
}