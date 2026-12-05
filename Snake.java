package com.dcu.snake;

import java.util.ArrayList;
import java.util.List;

public class Snake {
    private List<Point> body;
    private Direction dir;
    private boolean growNext = false;

    public Snake(int startX, int startY) {
        body = new ArrayList<>();
        body.add(new Point(startX, startY));
        body.add(new Point(startX - 1, startY));
        body.add(new Point(startX - 2, startY));
        dir = Direction.RIGHT;
    }

    public void setDirection(Direction newDir) {
        if (!dir.isOpposite(newDir)) {
            dir = newDir;
        }
    }

    public void move() {
        Point head = body.get(0);
        Point newHead = switch (dir) {
            case UP -> new Point(head.x, head.y - 1);
            case DOWN -> new Point(head.x, head.y + 1);
            case LEFT -> new Point(head.x - 1, head.y);
            case RIGHT -> new Point(head.x + 1, head.y);
        };
        body.add(0, newHead);
        if (!growNext) {
            body.remove(body.size() - 1);
        } else {
            growNext = false;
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
