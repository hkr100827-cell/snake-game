package com.dcu.snake;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

/**
 * 游戏主面板：负责键盘输入、游戏循环与绘制。
 * 外观走“深靛星空 + 青蓝渐变蛇身 + 玫红果实”的霓虹配色。
 */
public class GamePanel extends JPanel implements Runnable {
    private static final int CELL = 22;
    private static final int COLS = 26;
    private static final int ROWS = 20;

    private Thread gameThread;
    private boolean running = false;
    private boolean paused = false;
    private boolean started = false;
    private boolean gameOver = false;

    private Snake snake;
    private Food food;
    private int score = 0;

    public GamePanel() {
        setPreferredSize(new Dimension(COLS * CELL, ROWS * CELL));
        setBackground(new Color(16, 20, 38));
        setFocusable(true);
        initGame();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int code = e.getKeyCode();
                if (gameOver) {
                    if (code == KeyEvent.VK_ENTER) startGame();
                    return;
                }
                switch (code) {
                    case KeyEvent.VK_UP:
                    case KeyEvent.VK_W:
                        snake.setDirection(Direction.UP);
                        break;
                    case KeyEvent.VK_DOWN:
                    case KeyEvent.VK_S:
                        snake.setDirection(Direction.DOWN);
                        break;
                    case KeyEvent.VK_LEFT:
                    case KeyEvent.VK_A:
                        snake.setDirection(Direction.LEFT);
                        break;
                    case KeyEvent.VK_RIGHT:
                    case KeyEvent.VK_D:
                        snake.setDirection(Direction.RIGHT);
                        break;
                    case KeyEvent.VK_SPACE:
                        paused = !paused;
                        break;
                    default:
                        break;
                }
            }
        });
    }

    private void initGame() {
        snake = new Snake(10, 10);
        food = new Food(COLS, ROWS);
        food.spawn(snake.getBody());
        score = 0;
        paused = false;
        gameOver = true;
        started = false;
    }

    private void startGame() {
        initGame();
        started = true;
        gameOver = false;
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while (running) {
            if (!paused) update();
            repaint();
            try {
                Thread.sleep(120);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void update() {
        snake.move();
        Point head = snake.getBody().get(0);

        if (head.x < 0 || head.x >= COLS || head.y < 0 || head.y >= ROWS || snake.hitSelf()) {
            running = false;
            gameOver = true;
            return;
        }

        if (head.equals(food.getPos())) {
            snake.grow();
            score += 10;
            food.spawn(snake.getBody());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 背景网格点
        g2.setColor(new Color(255, 255, 255, 18));
        for (int x = 0; x < COLS; x++) {
            for (int y = 0; y < ROWS; y++) {
                g2.fillRect(x * CELL + CELL / 2 - 1, y * CELL + CELL / 2 - 1, 2, 2);
            }
        }

        // 果实：光晕 + 圆形
        Point f = food.getPos();
        int fx = f.x * CELL + CELL / 2;
        int fy = f.y * CELL + CELL / 2;
        g2.setColor(new Color(255, 90, 140, 60));
        g2.fillOval(fx - CELL, fy - CELL, CELL * 2, CELL * 2);
        g2.setColor(new Color(255, 90, 140));
        g2.fillOval(fx - 6, fy - 6, 12, 12);

        // 蛇：头部到尾部渐变
        List<Point> body = snake.getBody();
        for (int i = body.size() - 1; i >= 0; i--) {
            Point p = body.get(i);
            Color c = lerp(new Color(61, 255, 200), new Color(106, 92, 255), (double) i / body.size());
            g2.setColor(c);
            g2.fillRoundRect(p.x * CELL + 2, p.y * CELL + 2, CELL - 4, CELL - 4, 8, 8);
        }
        drawEyes(g2, body.get(0));

        // 分数
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        g2.drawString("Score: " + score, 10, 22);

        if (paused && !gameOver) {
            centerText(g2, "暂停 · 按空格继续", 0);
        }

        if (gameOver) {
            g2.setColor(new Color(0, 0, 0, 150));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 22));
            if (started) {
                centerText(g2, "游戏结束", -24);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 16));
                centerText(g2, "Score: " + score, 8);
                centerText(g2, "按回车重新开始", 36);
            } else {
                centerText(g2, "霓虹贪吃蛇", -20);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 16));
                centerText(g2, "方向键 / WASD 移动 · 空格暂停", 12);
                centerText(g2, "按回车开始", 38);
            }
        }
    }

    private void drawEyes(Graphics2D g2, Point head) {
        int cx = head.x * CELL + CELL / 2;
        int cy = head.y * CELL + CELL / 2;
        int e1x, e1y, e2x, e2y;
        switch (snake.getDirection()) {
            case UP:
                e1x = cx - 4; e1y = cy - 4; e2x = cx + 4; e2y = cy - 4;
                break;
            case DOWN:
                e1x = cx - 4; e1y = cy + 4; e2x = cx + 4; e2y = cy + 4;
                break;
            case LEFT:
                e1x = cx - 4; e1y = cy - 4; e2x = cx - 4; e2y = cy + 4;
                break;
            default:
                e1x = cx + 4; e1y = cy - 4; e2x = cx + 4; e2y = cy + 4;
        }
        g2.setColor(Color.BLACK);
        g2.fillOval(e1x - 2, e1y - 2, 4, 4);
        g2.fillOval(e2x - 2, e2y - 2, 4, 4);
    }

    private void centerText(Graphics2D g2, String text, int dy) {
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(text)) / 2;
        int y = getHeight() / 2 + dy;
        g2.drawString(text, x, y);
    }

    private Color lerp(Color a, Color b, double t) {
        int r = (int) (a.getRed() + (b.getRed() - a.getRed()) * t);
        int g = (int) (a.getGreen() + (b.getGreen() - a.getGreen()) * t);
        int bl = (int) (a.getBlue() + (b.getBlue() - a.getBlue()) * t);
        return new Color(r, g, bl);
    }
}
