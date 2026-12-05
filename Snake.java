package com.dcu.snake;

import java.util.ArrayList;
import java.util.List;

/**
 * 뱀의 몸통과 이동 규칙을 관리하는 도메인 모델.
 */
public class Snake {

    private final List<Point> body = new ArrayList<>();
    private Direction direction = Direction.RIGHT;
    private boolean growing = false;

    /**
     * @param startX        머리의 시작 x 좌표(픽셀)
     * @param startY        머리의 시작 y 좌표(픽셀)
     * @param blockSize     한 칸의 크기(픽셀)
     * @param initialLength 초기 몸 길이
     */
    public Snake(int startX, int startY, int blockSize, int initialLength) {
        for (int i = 0; i < initialLength; i++) {
            body.add(new Point(startX - i * blockSize, startY));
        }
    }

    /**
     * 진행 방향을 바꾼다. 현재 방향과 반대 방향으로는 바꿀 수 없다.
     */
    public void setDirection(Direction next) {
        if (!direction.isOpposite(next)) {
            this.direction = next;
        }
    }

    public Direction getDirection() {
        return direction;
    }

    public Point getHead() {
        return body.get(0);
    }

    public List<Point> getBody() {
        return body;
    }

    /**
     * 다음 이동 시 머리가 위치하게 될 좌표를 계산한다(실제 이동은 하지 않음).
     */
    public Point nextHead(int blockSize) {
        Point head = getHead();
        switch (direction) {
            case UP:
                return new Point(head.x, head.y - blockSize);
            case DOWN:
                return new Point(head.x, head.y + blockSize);
            case LEFT:
                return new Point(head.x - blockSize, head.y);
            default:
                return new Point(head.x + blockSize, head.y);
        }
    }

    /**
     * 머리를 다음 칸으로 옮긴다.
     * 성장 상태이면 꼬리를 유지하고, 아니면 꼬리를 한 칸 제거한다.
     */
    public void move(Point nextHead) {
        body.add(0, nextHead);
        if (growing) {
            growing = false;
        } else {
            body.remove(body.size() - 1);
        }
    }

    /**
     * 먹이를 먹어 다음 이동 때 몸이 길어지도록 표시한다.
     */
    public void grow() {
        growing = true;
    }

    /**
     * 주어진 좌표가 뱀 몸통과 겹치는지 검사한다.
     */
    public boolean hits(Point p) {
        return body.contains(p);
    }

    /**
     * 머리가 자기 몸통에 부딪혔는지 검사한다.
     */
    public boolean hitsSelf() {
        Point head = getHead();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }

    public int length() {
        return body.size();
    }
}
