package com.dcu.snake;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

/**
 * 게임 화면을 그리는 JPanel.
 * 게임 루프는 별도 스레드(Runnable)로 동작하며, 키 입력으로 방향과 일시정지를 제어한다.
 */
public class GamePanel extends JPanel implements Runnable {

    static final int COLS = 20;
    static final int ROWS = 18;
    static final int BLOCK = 20;
    private static final int TICK_MS = 150;

    private Snake snake;
    private Food food;
    private int score = 0;

    private boolean running = false;
    private boolean paused = false;
    private boolean gameOver = false;
    private Thread gameThread;

    public GamePanel() {
        setPreferredSize(new Dimension(COLS * BLOCK, ROWS * BLOCK));
        setBackground(Color.BLACK);
        // 키 포커스를 Panel이 직접 받도록 설정한다.
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        initGame();
        bindInput();
    }

    private void initGame() {
        snake = new Snake(10 * BLOCK, 9 * BLOCK, BLOCK, 3);
        food = new Food(COLS, ROWS, BLOCK);
        food.spawn(snake);
        score = 0;
        paused = false;
        gameOver = false;
    }

    private void bindInput() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        snake.setDirection(Direction.UP);
                        break;
                    case KeyEvent.VK_DOWN:
                        snake.setDirection(Direction.DOWN);
                        break;
                    case KeyEvent.VK_LEFT:
                        snake.setDirection(Direction.LEFT);
                        break;
                    case KeyEvent.VK_RIGHT:
                        snake.setDirection(Direction.RIGHT);
                        break;
                    case KeyEvent.VK_SPACE:
                        togglePause();
                        break;
                    default:
                        break;
                }
            }
        });

        // 화면을 클릭하면 Panel에 키 포커스가 다시 돌아오도록 한다.
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                requestFocusInWindow();
            }
        });
    }

    /**
     * 게임 스레드를 시작한다.
     */
    public void start() {
        if (gameThread == null || !gameThread.isAlive()) {
            running = true;
            gameThread = new Thread(this);
            gameThread.start();
        }
    }

    private void togglePause() {
        if (!gameOver) {
            paused = !paused;
        }
    }

    @Override
    public void run() {
        while (running) {
            if (!paused && !gameOver) {
                step();
            }
            repaint();
            try {
                Thread.sleep(TICK_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    /**
     * 한 프레임(한 칸 이동)의 게임 규칙을 처리한다.
     */
    private void step() {
        Point next = snake.nextHead(BLOCK);

        // 벽 충돌 검사
        if (next.x < 0 || next.x >= COLS * BLOCK
                || next.y < 0 || next.y >= ROWS * BLOCK) {
            endGame();
            return;
        }

        snake.move(next);

        // 자기 몸통 충돌 검사
        if (snake.hitsSelf()) {
            endGame();
            return;
        }

        // 먹이 섭취 검사
        if (next.equals(food.getPosition())) {
            snake.grow();
            score += 10;
            food.spawn(snake);
        }
    }

    private void endGame() {
        gameOver = true;
        SwingUtilities.invokeLater(() ->
                JOptionPane.showMessageDialog(this, "Game Over! Score: " + score));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawGrid(g);

        // 먹이
        g.setColor(Color.RED);
        Point f = food.getPosition();
        g.fillOval(f.x + 3, f.y + 3, BLOCK - 6, BLOCK - 6);

        // 뱀
        List<Point> body = snake.getBody();
        for (int i = 0; i < body.size(); i++) {
            Point p = body.get(i);
            g.setColor(i == 0 ? Color.GREEN : Color.LIGHT_GRAY);
            g.fillRect(p.x, p.y, BLOCK - 1, BLOCK - 1);
        }

        // 점수
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Score: " + score, 10, 18);

        if (paused && !gameOver) {
            drawCenterMessage(g, "PAUSED - SPACE to resume");
        }
        if (gameOver) {
            drawCenterMessage(g, "GAME OVER - Score: " + score);
        }
    }

    private void drawGrid(Graphics g) {
        g.setColor(new Color(30, 30, 30));
        for (int x = 0; x <= COLS; x++) {
            g.drawLine(x * BLOCK, 0, x * BLOCK, ROWS * BLOCK);
        }
        for (int y = 0; y <= ROWS; y++) {
            g.drawLine(0, y * BLOCK, COLS * BLOCK, y * BLOCK);
        }
    }

    private void drawCenterMessage(Graphics g, String message) {
        g.setColor(new Color(0, 0, 0, 160));
        g.fillRect(0, getHeight() / 2 - 20, getWidth(), 40);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        FontMetrics fm = g.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(message)) / 2;
        g.drawString(message, x, getHeight() / 2 + 5);
    }
}
