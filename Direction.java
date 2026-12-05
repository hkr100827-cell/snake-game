package com.dcu.snake;

/**
 * 뱀의 이동 방향을 나타내는 열거형.
 */
public enum Direction {
    UP, DOWN, LEFT, RIGHT;

    /**
     * 서로 반대 방향인지 검사한다.
     * 뱀이 진행 중에 180도로 뒤집어지는 것을 막기 위해 사용한다.
     */
    public boolean isOpposite(Direction other) {
        return (this == UP && other == DOWN)
                || (this == DOWN && other == UP)
                || (this == LEFT && other == RIGHT)
                || (this == RIGHT && other == LEFT);
    }
}
