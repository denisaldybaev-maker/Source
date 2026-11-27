package com.nexora.source.code;

import com.nexora.source.code.jsonconf.Jsonconfig;
import com.nexora.source.code.jsonconf.JsonconfigPlusWin;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class Controller extends JPanel {
    Random random = new Random();
    Jsonconfig jsonconfig = new Jsonconfig();
    private int x = random.nextInt(550);
    private int y = random.nextInt(350);
    private int x1 = 140;
    private int y1 = 140;
    static int speed = 1;
    public Controller() {
        jsonconfig.SJsonconfig();
        System.out.println(x + ", " + y);
        setBackground(Color.BLACK);

        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (x == x1 && y == y1) Win();
                int Key = e.getKeyCode();
                if (Key == KeyEvent.VK_W) y1 -= speed;
                if (Key == KeyEvent.VK_S) y1 += speed;
                if (Key == KeyEvent.VK_A) x1 -= speed;
                if (Key == KeyEvent.VK_D) x1 += speed;
                if (Key == KeyEvent.VK_R) speed += 1;
                if (Key == KeyEvent.VK_F) speed -= 1;
                if (Key == KeyEvent.VK_F12) passkey();
                if (speed < 1) speed = 1;
                if (speed > 10) speed = 10;
                repaint();
            }
        });
    }

    public static void SController() {
        Controller SGame = new Controller();

        JFrame window = new JFrame("Source");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(600, 400);
        window.add(SGame);
        window.setLocationRelativeTo(null);
        window.setVisible(true);
        SGame.warning();

    }

    public void passkey() {
        String key = JOptionPane.showInputDialog(null);
        if (key != null && key.equals("30062006")) {
            Win();
        }
    }

    public void warning() {
        JOptionPane.showMessageDialog(
                Controller.this,
                "здесь тебе нужно закрыть жёлтый квадрат\n" +
                        "после этого игра закроется\n" +
                        "управление на w,a,s,d\n" +
                        "скорость от 1 до 10\n" +
                        "r - плюс скорость\n" +
                        "f - минус скорость" +
                        "к сожалению игра не поддерживает RU раскладку\n" +
                        "переключись на EN раскладку\n\n" +
                        "version " + jsonconfig.version +
                        "\n побед: " + jsonconfig.winGame,
                "правила и пояснение",
                JOptionPane.WARNING_MESSAGE
        );
    }

    public void Win() {
        JsonconfigPlusWin jsonconfigPlusWin = new JsonconfigPlusWin();
        jsonconfigPlusWin.SJsonconfigPlusWin();
        Jsonconfig jsonconfig = new Jsonconfig();
        jsonconfig.SJsonconfig();
        JOptionPane.showMessageDialog(
                Controller.this,
                "игра закроется,\n" +
                        "побед: " + jsonconfig.winGame,
                "предупреждение и инфо",
                JOptionPane.WARNING_MESSAGE
        );
        System.exit(0);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.setColor(new Color(111, 222, 210));
        g.drawString("скорость: " + String.valueOf(Controller.speed), 50, 60);

        g.setColor(Color.ORANGE);
        g.fillRect(x, y, 40, 40);
        g.setColor(Color.BLUE);
        g.fillRect(x1, y1, 40, 40);
    }
}
