import java.util.Set;

final class Ship {
    private final String name;
    private final Set<String> remainingSquares;

    Ship(String name, Set<String> squares) {
        this.name = name;
        this.remainingSquares = squares;
    }

    boolean takeHit(String square) {
        return remainingSquares.remove(square);
    }

    boolean isSunk() {
        return remainingSquares.isEmpty();
    }

    String getName() {
        return name;
    }
}