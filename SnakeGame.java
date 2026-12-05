package com.dcu.snake;

import javax.swing.*;

/**
 * 프로그램 진입점(main).
 * JFrame을 생성하고 GamePanel을 올린 뒤 게임 스레드를 시작한다.
 */
public class SnakeGame extends JFrame {

    public SnakeGame() {
        setTitle("Snake Game - Java Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        GamePanel panel = new GamePanel();
        add(panel);
        pack();
        setLocationRelativeTo(null);

        panel.start();
        panel.requestFocusInWindow();
    }

    public static void main(String[] args) {
        // Swing 컴포넌트는 이벤트 디스패치 스레드에서 생성한다.
        SwingUtilities.invokeLater(() -> new SnakeGame().setVisible(true));
    }
}
