package com.dcu.snake;

import java.util.Random;
import java.util.List;

public class Food {
    private Point pos;
    private final int width;
    private final int height;
    private final Random rand = new Random();

    public Food(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void spawn(List<Point> snakeBody) {
        Point newP;
        do {
            int x = rand.nextInt(width);
            int y = rand.nextInt(height);
            newP = new Point(x, y);
        } while (snakeBody.contains(newP));
        pos = newP;
    }

    public Point getPos() {
        return pos;
    }
}
