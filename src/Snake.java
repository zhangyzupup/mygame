import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

class GamePanel extends JPanel implements ActionListener, KeyListener {
    static final int UNIT = 25, COL = 24, ROW = 24, DELAY = 120;
    final int[] snakeX = new int[COL * ROW];
    final int[] snakeY = new int[COL * ROW];
    int snakeLen = 3, foodX, foodY, score;
    char dir = 'R';
    Timer timer;

    public GamePanel() {
        setPreferredSize(new Dimension(COL * UNIT, ROW * UNIT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        // 初始蛇
        snakeX[0] = 5; snakeY[0] = 5;
        snakeX[1] = 4; snakeY[1] = 5;
        snakeX[2] = 3; snakeY[2] = 5;
        newFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    void newFood() {
        foodX = (int) (Math.random() * COL);
        foodY = (int) (Math.random() * ROW);
    }

    void move() {
        for (int i = snakeLen - 1; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }
        switch (dir) {
            case 'R': snakeX[0]++; break;
            case 'L': snakeX[0]--; break;
            case 'U': snakeY[0]--; break;
            case 'D': snakeY[0]++; break;
        }
        // 吃食物
        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            snakeLen++;
            score++;
            newFood();
        }
        // 撞墙
        if (snakeX[0] < 0 || snakeX[0] >= COL || snakeY[0] < 0 || snakeY[0] >= ROW) timer.stop();
        // 撞自己
        for (int i = 1; i < snakeLen; i++)
            if (snakeX[0] == snakeX[i] && snakeY[0] == snakeY[i]) timer.stop();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 食物
        g.setColor(Color.RED);
        g.fillOval(foodX * UNIT, foodY * UNIT, UNIT, UNIT);
        // 蛇
        for (int i = 0; i < snakeLen; i++) {
            g.setColor(i == 0 ? Color.GREEN : new Color(45, 180, 0));
            g.fillRect(snakeX[i] * UNIT, snakeY[i] * UNIT, UNIT, UNIT);
        }
        // 分数
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 25);
        // Game Over
        if (!timer.isRunning()) {
            g.setColor(Color.RED);
            g.setFont(new Font("SansSerif", Font.BOLD, 50));
            g.drawString("GAME OVER", 150, 300);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:  if (dir != 'R') dir = 'L'; break;
            case KeyEvent.VK_RIGHT: if (dir != 'L') dir = 'R'; break;
            case KeyEvent.VK_UP:    if (dir != 'D') dir = 'U'; break;
            case KeyEvent.VK_DOWN:  if (dir != 'U') dir = 'D'; break;
            case KeyEvent.VK_SPACE:
                if (!timer.isRunning()) {
                    snakeLen = 3; score = 0; dir = 'R';
                    snakeX[0] = 5; snakeY[0] = 5;
                    snakeX[1] = 4; snakeY[1] = 5;
                    snakeX[2] = 3; snakeY[2] = 5;
                    newFood(); timer.start();
                }
                break;
        }
    }
    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
public class Snake {
    public static void main(String[] args) {
        JFrame f = new JFrame("Snake");
        f.setDefaultCloseOperation(3);
        f.setResizable(false);

        GamePanel panel = new GamePanel();
        f.add(panel);
        f.pack();              // 按面板首选大小自动设窗口大小
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}


