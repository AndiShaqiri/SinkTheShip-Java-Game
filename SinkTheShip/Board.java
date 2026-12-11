import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

final class Board {
    private static final int BOARD_SIZE = 7;
    private static final int SHIP_LENGTH = 3;

    static List<Ship> placeFleet(Random random) {
        List<Ship> fleet = new ArrayList<>();
        Set<String> occupied = new HashSet<>();

        for (String name : new String[] {"Kestrel", "Heron", "Osprey"}) {
            List<Set<String>> available = new ArrayList<>();
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int column = 0; column < BOARD_SIZE; column++) {
                    addPlacement(available, occupied, row, column, 0, 1);
                    addPlacement(available, occupied, row, column, 1, 0);
                }
            }

            Set<String> squares = available.get(random.nextInt(available.size()));
            occupied.addAll(squares);
            fleet.add(new Ship(name, squares));
        }

        return fleet;
    }

    private static void addPlacement(List<Set<String>> available, Set<String> occupied,
                                     int row, int column, int rowStep, int columnStep) {
        if (row + (SHIP_LENGTH - 1) * rowStep >= BOARD_SIZE
                || column + (SHIP_LENGTH - 1) * columnStep >= BOARD_SIZE) {
            return;
        }

        Set<String> squares = new HashSet<>();
        for (int i = 0; i < SHIP_LENGTH; i++) {
            String square = Character.toString((char) ('A' + row + i * rowStep))
                    + (column + i * columnStep);
            if (occupied.contains(square)) {
                return;
            }
            squares.add(square);
        }
        available.add(squares);
    }
}