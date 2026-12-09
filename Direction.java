package com.dcu.snake;

/**
 * 蛇头朝向。额外提供 opposite()，用于“禁止直接掉头”的判断。
 */
public enum Direction {
    UP, DOWN, LEFT, RIGHT;

    public boolean isOpposite(Direction other) {
        return this.opposite() == other;
    }

    public Direction opposite() {
        switch (this) {
            case UP:
                return DOWN;
            case DOWN:
                return UP;
            case LEFT:
                return RIGHT;
            default:
                return LEFT;
        }
    }
}
