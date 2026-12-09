package com.dcu.snake;

import java.util.List;
import java.util.Random;

/** 食物：在网格上随机生成，且不会落在蛇身里。 */
public class Food {
    private Point pos;
    private final int cols;
    private final int rows;
    private final Random rand = new Random();

    public Food(int cols, int rows) {
        this.cols = cols;
        this.rows = rows;
    }

    public void spawn(List<Point> snakeBody) {
        Point next;
        do {
            next = new Point(rand.nextInt(cols), rand.nextInt(rows));
        } while (snakeBody.contains(next));
        pos = next;
    }

    public Point getPos() {
        return pos;
    }
}
