package com.dcu.snake;

public enum Direction {
    UP, DOWN, LEFT, RIGHT;

    // 禁止直接掉头
    public boolean isOpposite(Direction other) {
        return switch (this) {
            case UP -> other == DOWN;
            case DOWN -> other == UP;
            case LEFT -> other == RIGHT;
            case RIGHT -> other == LEFT;
        };
    }
}
