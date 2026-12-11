# Sink the Ship

Sink the Ship is a single-player, Battleship-style game for the terminal, written in Java. Find three ships hidden on a 7×7 grid and try to sink them in as few guesses as possible. The fleet is placed randomly each round.

## Run locally

You'll need a JDK with `javac`. Tested with Java 21. No external libraries or build tools are required.

Clone the repository, then run these commands from its root in PowerShell, macOS, or Linux:

```sh
javac -d out SinkTheShip/Board.java SinkTheShip/Ship.java SinkTheShip/SinkTheShip.java
java -cp out SinkTheShip
```

## How to play

- Guess a coordinate from `A0` through `G6`, such as `B4`. Letters are rows; numbers are columns.
- Each ship occupies three consecutive squares, either horizontally or vertically. Ships do not overlap.
- The game tells you when you hit, miss, or sink a ship. It shows your total guesses once all three ships are sunk.

Example opening from one round (the fleet changes each time):

```text
Sink the Ship
Find three hidden ships on a 7-by-7 grid.
Each ship occupies three squares in a row or column.
Enter A0 through G6, such as B4.
Your guess: A0
Miss!
Your guess: A1
Miss!
Your guess: A2
Hit!
```

## Source files

- [`SinkTheShip.java`](SinkTheShip/SinkTheShip.java) handles the game loop, input, and scoring.
- [`Board.java`](SinkTheShip/Board.java) finds valid placements and randomly places the fleet.
- [`Ship.java`](SinkTheShip/Ship.java) tracks each ship's remaining squares.

## Credits

I built this project while working through the Battleship-style exercise in *Head First Java* (O’Reilly Media).
