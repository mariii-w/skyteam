package model;
import java.util.Scanner;

public class CoPilot extends Player{
    private Radio radio;

    public CoPilot(String name, Airplane airplane){
        super(name, "CoPilot");
        this.airplane=airplane;
        radio = new Radio("2");
    }

    public void useRadio(int currentPosition){
        Scanner scanner = new Scanner(System.in);

        System.out.println("CoPilot, choose a field (0 or 1): ");
        int chosenField = scanner.nextInt();

        while (chosenField != 0 && chosenField != 1) {
            System.out.println("Invalid choice. Please choose field 0 or 1:");
            chosenField = scanner.nextInt();
        }

        radio.useRadio(currentPosition, dices.get(0).getDiceValue(), chosenField); //assuming the first dice is put on radio field.., will change this later
    }
    
    public void adjustFlaps(int diceValue){
        airplane.getFlaps().deployFlaps(diceValue, airplane);
    }
}
