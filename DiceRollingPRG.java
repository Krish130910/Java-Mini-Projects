import java.util.Random;
import java.util.Scanner; 
public class DiceRollingPRG {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int numOfDice;
        int total = 0;

        System.out.println("Welcome to the Dice Rolling Program!");
        System.out.println("Enter the number of dice to roll: ");
        numOfDice = scanner.nextInt();

        if(numOfDice > 0){
            for(int i = 0; i < numOfDice; i++) {
                int roll = random.nextInt(1, 7); 
                printdie(roll);
                System.out.println("you rolled: " + roll);
                total += roll;
            }
            System.out.println("total: " + total);
        }
        else {
            System.out.println("Number of dice must be positive.");
        }
        scanner.close();
    }

    static void printdie(int roll){
        String dice1 = """
                 -------
                |       |
                |   ●   |
                |       |
                 -------     
                """;  

        String dice2 = """
                 -------
                |●      |
                |   ●   |
                |       |
                 -------     
                """;

        String dice3 = """
                 -------
                |●      |
                |   ●   |
                |     ● |
                 -------     
                """;

        String dice4 = """
                 -------
                |●     ●|
                |       |
                |●     ●|
                 -------     
                """;

        String dice5 = """
                 -------
                |●     ●|
                |   ●   |
                |●     ●|
                 -------     
                """;

        String dice6 = """
                 -------
                |●     ●|
                |●     ●|
                |●     ●|
                 -------     
                """;
        
        switch(roll){
            case 1 -> System.out.println(dice1);
            case 2 -> System.out.println(dice2);
            case 3 -> System.out.println(dice3);
            case 4 -> System.out.println(dice4);
            case 5 -> System.out.println(dice5);
            case 6 -> System.out.println(dice6);
            default -> System.out.println("Invalid roll");
        }
    }
}
