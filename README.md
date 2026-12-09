## Project Introduction

This is a Snake game implemented with Java Swing for the final course project. It supports snake movement, growing after eating food, collision detection, pausing and restarting.

## Reason for Topic Selection

Snake has clear logic. It is suitable for practicing Java object-oriented programming, GUI drawing, keyboard event handling and multi-threading. It helps consolidate programming knowledge and is easy to develop and debug.

## Related Research

References include materials about Java Swing graphics rendering, keyboard listeners and game loops. I studied game state control, grid coordinate management, wall and self-collision detection.

## Program Design

The project is divided into object-oriented modules:

- `Direction`: Enum for moving directions, preventing the snake from turning back and colliding immediately
- `Point`: Stores grid coordinates
- `Food`: Generates food at random positions
- `Snake`: Manages the snake’s body, movement, growth and collision check
- `GamePanel`: Draws the game screen, captures keyboard input and runs the game loop
- `SnakeGame`: Main entry class to create the game window

## Program Implementation

`JPanel` from Swing is used for rendering. Arrow keys and WASD control movement. A timer controls the game refresh rate. The snake grows when eating food. The game ends if it hits the wall or itself. Press Space to pause and Enter to restart.

## Running and Result

1. Compile: `javac -d out src/com/dcu/snake/*.java`
2. Run: `java -cp out com.dcu.snake.SnakeGame`
A game window will pop up. Control the snake to eat food and gain scores. The game stops on collision and supports pause and restart.

## Result Analysis and Discussion

The core functions of Snake work stably. Possible improvements include difficulty levels, score saving, sound effects and custom skins. Currently the speed is fixed; it can be adjusted to increase with the score.

## References

[1] Official Java Swing Documentation
[2] Java Object-Oriented Programming Textbook

## Source Code Note

All source files are placed under `src/com/dcu/snake/` with comments inside. **AI was used to assist with code writing, structure arrangement and document revision. The core logic understanding, verification and adjustment were completed by myself.** References to public resources are marked properly.

## Additional Information

The whole project is uploaded to GitHub. I am the repository owner with multiple commit records.oject is uploaded to GitHub. I am the repository owner with multiple commit records.
