import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class SinkTheShip {
    public static void main(String[] args) {
        play(new Scanner(System.in), new Random());
    }

    static void play(Scanner input, Random random) {
        List<Ship> fleet = Board.placeFleet(random);
        int guesses = 0;

        System.out.println("Sink the Ship");
        System.out.println("Find three hidden ships on a 7-by-7 grid.");
        System.out.println("Each ship occupies three squares in a row or column.");
        System.out.println("Enter A0 through G6, such as B4.");

        while (!fleet.isEmpty()) {
            System.out.print("Your guess: ");
            if (!input.hasNextLine()) {
                System.out.println();
                return;
            }

            String guess = input.nextLine().trim().toUpperCase(Locale.ROOT);
            guesses++;

            Ship target = null;
            for (Ship ship : fleet) {
                if (ship.takeHit(guess)) {
                    target = ship;
                    break;
                }
            }

            if (target == null) {
                System.out.println("Miss!");
            } else if (target.isSunk()) {
                fleet.remove(target);
                System.out.println("You sank the " + target.getName() + "!");
            } else {
                System.out.println("Hit!");
            }
        }

        System.out.println("You sank all three ships in " + guesses + " guesses.");
    }
}