package com.dcu.snake;

import java.util.ArrayList;
import java.util.List;

/** 蛇：身体由一串坐标点组成，头在列表第一个。 */
public class Snake {
    private final List<Point> body = new ArrayList<>();
    private Direction dir;
    private boolean growNext = false;

    public Snake(int startX, int startY) {
        body.add(new Point(startX, startY));
        body.add(new Point(startX - 1, startY));
        body.add(new Point(startX - 2, startY));
        dir = Direction.RIGHT;
    }

    public void setDirection(Direction newDir) {
        // 不允许直接掉头
        if (!dir.isOpposite(newDir)) {
            dir = newDir;
        }
    }

    public void move() {
        Point head = body.get(0);
        Point newHead;
        switch (dir) {
            case UP:
                newHead = new Point(head.x, head.y - 1);
                break;
            case DOWN:
                newHead = new Point(head.x, head.y + 1);
                break;
            case LEFT:
                newHead = new Point(head.x - 1, head.y);
                break;
            default:
                newHead = new Point(head.x + 1, head.y);
        }
        body.add(0, newHead);
        if (growNext) {
            growNext = false;
        } else {
            body.remove(body.size() - 1);
        }
    }

    public void grow() {
        growNext = true;
    }

    public boolean hitSelf() {
        Point head = body.get(0);
        return body.subList(1, body.size()).contains(head);
    }

    public List<Point> getBody() {
        return body;
    }

    public Direction getDirection() {
        return dir;
    }
}
