package com.dcu.snake;

import javax.swing.*;

/** 程序入口：创建窗口并放入游戏面板。 */
public class SnakeGame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("霓虹贪吃蛇");
        GamePanel panel = new GamePanel();
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        panel.requestFocus();
    }
}
