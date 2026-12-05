package com.dcu.snake;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GamePanel extends JPanel implements Runnable {
    private static final int CELL_SIZE = 20;
    private static final int COLS = 25;
    private static final int ROWS = 20;
    private final int PANEL_W = COLS * CELL_SIZE;
    private final int PANEL_H = ROWS * CELL_SIZE;

    private Thread gameThread;
    private boolean running = false;
    private boolean paused = false;

    private Snake snake;
    private Food food;
    private int score = 0;

    public GamePanel() {
        this.setPreferredSize(new Dimension(PANEL_W, PANEL_H));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (!running) return;
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP -> snake.setDirection(Direction.UP);
                    case KeyEvent.VK_DOWN -> snake.setDirection(Direction.DOWN);
                    case KeyEvent.VK_LEFT -> snake.setDirection(Direction.LEFT);
                    case KeyEvent.VK_RIGHT -> snake.setDirection(Direction.RIGHT);
                    case KeyEvent.VK_SPACE -> paused = !paused;
                }
            }
        });
        startGame();
    }

    public void startGame() {
        snake = new Snake(10, 10);
        food = new Food(COLS, ROWS);
        food.spawn(snake.getBody());
        score = 0;
        running = true;
        paused = false;
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while (running) {
            if (!paused) {
                update();
            }
            repaint();
            try {
                Thread.sleep(120);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void update() {
        snake.move();
        Point head = snake.getBody().get(0);
        // 撞墙
        if (head.x < 0 || head.x >= COLS || head.y < 0 || head.y >= ROWS) {
            gameOver();
            return;
        }
        // 撞自己
        if (snake.hitSelf()) {
            gameOver();
            return;
        }
        // 吃到食物
        if (head.equals(food.getPos())) {
            snake.grow();
            score += 10;
            food.spawn(snake.getBody());
        }
    }

    private void gameOver() {
        running = false;
        JOptionPane.showMessageDialog(this, "게임 끝! 점수: " + score);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!running) return;
        // 食物
        g.setColor(Color.RED);
        Point f = food.getPos();
        g.fillRect(f.x * CELL_SIZE, f.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        // 蛇
        g.setColor(Color.GREEN);
        for (Point p : snake.getBody()) {
            g.fillRect(p.x * CELL_SIZE, p.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        }
        // 分数
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        if (paused) {
            g.drawString("일시정지 (스페이스바)", 10, 40);
        }
    }
}
