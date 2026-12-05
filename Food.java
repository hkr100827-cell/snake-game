package com.dcu.snake;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * 먹이의 위치를 생성하고 관리한다.
 * 먹이는 뱀 몸통 위에 생기지 않도록 격자 범위 안에서 무작위로 배치된다.
 */
public class Food {

    private Point position;
    private final int cols;
    private final int rows;
    private final int blockSize;
    private final Random random = new Random();

    public Food(int cols, int rows, int blockSize) {
        this.cols = cols;
        this.rows = rows;
        this.blockSize = blockSize;
    }

    public Point getPosition() {
        return position;
    }

    /**
     * 뱀 몸통이 차지하지 않은 빈 칸에 먹이를 다시 배치한다.
     */
    public void spawn(Snake snake) {
        Set<Point> occupied = new HashSet<>(snake.getBody());
        Point p;
        do {
            p = new Point(
                    random.nextInt(cols) * blockSize,
                    random.nextInt(rows) * blockSize
            );
        } while (occupied.contains(p));
        this.position = p;
    }
}
