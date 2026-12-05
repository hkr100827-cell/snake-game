# Snake Game — Java Swing

A classic Snake game built with **Java Swing** for the Java Programming course final project.
The game loop runs on a dedicated thread, keyboard input controls the snake, and the UI is separated from the game model.

## Features

- Arrow keys control the snake's direction (180° reversal is blocked)
- `Space` to pause / resume
- Random food placement that never overlaps the snake's body
- Wall collision and self-collision detection
- Score tracking (+10 per food)
- Game-over dialog with final score
- Click the game area to restore keyboard focus

## Tech Stack

- Java 8+
- Swing (`JFrame`, `JPanel`, `KeyAdapter`)
- Multi-threading (`Runnable` game loop)

## Project Structure

```
snake-game/
├── src/main/java/com/dcu/snake/
│   ├── SnakeGame.java    # JFrame entry point
│   ├── GamePanel.java   # Game loop, input handling, rendering
│   ├── Snake.java       # Snake body model and movement rules
│   ├── Food.java        # Food spawn logic
│   ├── Direction.java    # Direction enum + opposite check
│   └── Point.java        # Immutable grid coordinate
├── docs/
│   └── PROJECT_REPORT.md # Final project report (Korean)
└── README.md
```

## How to Run

### Command line

```bash
# compile
javac -d out $(find src -name "*.java")
# run
java -cp out com.dcu.snake.SnakeGame
```

### Eclipse / IntelliJ

1. Import the project as a Java project.
2. Run `SnakeGame.java` as a Java application.

## Controls

| Key | Action |
| --- | --- |
| ↑ / ↓ / ← / → | Change direction |
| Space | Pause / Resume |
| Mouse click on panel | Regain keyboard focus |

## Game Rules

- Eat the red food to grow and score 10 points.
- Hitting a wall or your own body ends the game.
- The snake cannot turn directly back on itself.

## License

Academic course project for personal submission only.
# snake-game
